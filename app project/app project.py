import tkinter as tk
from tkinter import messagebox, ttk
import mysql.connector
from mysql.connector import Error


SEMESTERS = ["Semester 1", "Semester 2", "Semester 3"]

SEMESTER_COURSES = {
    "Semester 1": {
        "21MAB101T": "Calculus and Linear Algebra",
        "21PYB102J": "Semiconductor Physics and Computational Methods",
        "21MES102L": "Engineering Graphics and Design",
        "21EES101T": "Electrical and Electronics Engineering",
        "21CSS101J": "Programming for Problem Solving",
        "21LEH101T": "Communicative English",
        "21CYM101T": "Environmental Science",
        "21LEM101T": "Constitution of India",
    },
    "Semester 2": {
        "21MAB102T": "Advanced Calculus and Complex Analysis",
        "21CYB101J": "Chemistry",
        "21BTB102T": "Introduction to Computational Biology",
        "21MES101L": "Basic Civil and Mechanical Workshop",
        "21LEH103T": "French",
        "21GNH101J": "Philosophy of Engineering",
        "21CSC101T": "Object Oriented Design and Programming",
        "21GNM101L": "Physical and Mental Health Using Yoga",
    },
    "Semester 3": {
        "21MAB201T": "Transforms and Boundary Value Problems",
        "21CSS201T": "Computer Organization and Architecture",
        "21LEM201T": "Professional Ethics",
        "21LEM202T": "Universal Human Values",
        "21CSC201J": "Data Structures and Algorithms",
        "21CSC202J": "Operating Systems",
        "21CSC203P": "Advanced Programming Practice",
    }
}

ALL_COURSES = {}
for sem_name, c_dict in SEMESTER_COURSES.items():
    ALL_COURSES.update(c_dict)

RATINGS = [("1 - Poor", 1), ("2 - Fair", 2), ("3 - Good", 3),
           ("4 - Very Good", 4), ("5 - Excellent", 5)]

'''SAMPLE_DATA = [
    ("FB101", "RA2111003010001", "Aarav Sharma", "Semester 3", "21CSC201J", "Data Structures and Algorithms", 5, "Excellent coverage of trees and graph algorithms. Hands-on labs were very helpful."),
    ("FB102", "RA2111003010002", "Diya Patel", "Semester 3", "21CSC202J", "Operating Systems", 4, "Good explanation of process scheduling and memory management concepts."),
    ("FB103", "RA2111003010003", "Rohan Verma", "Semester 3", "21MAB201T", "Transforms and Boundary Value Problems", 3, "Course pace was fast; more practice problems on Fourier series would be great."),
    ("FB104", "RA2111003010004", "Ananya Iyer", "Semester 1", "21CSS101J", "Programming for Problem Solving", 5, "Great practical programming assignments with real-world problems."),
    ("FB105", "RA2111003010005", "Kavya Nair", "Semester 2", "21CSC101T", "Object Oriented Design and Programming", 4, "Clear explanations of OOP principles and design patterns."),
    ("FB106", "RA2111003010006", "Vikram Singh", "Semester 3", "21LEM202T", "Universal Human Values - II: Understanding Harmony and Ethical Human Conduct", 5, "Very engaging and reflective sessions on ethics and human values."),
    ("FB107", "RA2111003010007", "Meera Reddy", "Semester 3", "21LEM201T", "Professional Ethics", 4, "Insightful case studies on engineering ethics and workplace integrity.")
]'''



class Database:
    def __init__(self):
        self.conn = mysql.connector.connect(host="localhost", user="root", password="root")
        self.cur = self.conn.cursor()
        self.cur.execute("CREATE DATABASE IF NOT EXISTS feedback")
        self.cur.execute("USE feedback")

        
        self.cur.execute("SHOW TABLES LIKE 'feedback'")
        table_exists = self.cur.fetchone()
        if table_exists:
            self.cur.execute("SHOW COLUMNS FROM feedback")
            cols = [r[0].lower() for r in self.cur.fetchall()]
            if "feedback_id" not in cols and "feedback id" not in cols:
                print("Updating database table schema to include feedback_id...")
                self.cur.execute("DROP TABLE feedback")
                table_exists = False
            elif "semester" not in cols:
                print("Adding 'semester' column to existing feedback table...")
                try:
                    self.cur.execute("ALTER TABLE feedback ADD COLUMN semester VARCHAR(20) AFTER name")
                    self.conn.commit()
                except Exception as e:
                    print("Could not alter table, recreating:", e)
                    self.cur.execute("DROP TABLE feedback")
                    table_exists = False

        if not table_exists:
            self.cur.execute("""
                CREATE TABLE IF NOT EXISTS feedback (
                    feedback_id VARCHAR(15) PRIMARY KEY,
                    reg_no      VARCHAR(20) NOT NULL,
                    name        VARCHAR(50) NOT NULL,
                    semester    VARCHAR(20),
                    course_code VARCHAR(10),
                    course_name VARCHAR(100),
                    rating      INT,
                    comments    TEXT NOT NULL
                )
            """)
            self.conn.commit()
            print("Created feedback table with feedback_id and semester columns.")

        print("Connected to MySQL database 'feedback'.")

        
        #self.seed_data()

    """def seed_data(self):
        insert_sql = "INSERT IGNORE INTO feedback VALUES (%s, %s, %s, %s, %s, %s, %s, %s)"
        self.cur.executemany(insert_sql, SAMPLE_DATA)
        self.conn.commit()
        print("Seeded sample feedback records into database.")"""

    def add(self, rec):
        self.cur.execute(
            "INSERT INTO feedback VALUES (%s, %s, %s, %s, %s, %s, %s, %s)", rec)
        self.conn.commit()

    def get(self, fid):
        query = "SELECT * FROM feedback WHERE feedback_id=%s"
        self.cur.execute(query, (fid,))
        return self.cur.fetchone()

    def get_by_reg(self, reg_no):
        query = "SELECT * FROM feedback WHERE reg_no=%s"
        self.cur.execute(query, (reg_no,))
        return self.cur.fetchone()

    def all(self):
        query = "SELECT * FROM feedback ORDER BY feedback_id"
        self.cur.execute(query)
        return self.cur.fetchall()

    def update(self, rec):
        fid, reg_no, name, sem, code, course, rating, comments = rec
        query = ("UPDATE feedback SET reg_no=%s, name=%s, semester=%s, course_code=%s, "
                 "course_name=%s, rating=%s, comments=%s WHERE feedback_id=%s")
        self.cur.execute(query, (reg_no, name, sem, code, course, rating, comments, fid))
        self.conn.commit()
        return self.cur.rowcount

    def delete(self, fid):
        query = "DELETE FROM feedback WHERE feedback_id=%s"
        self.cur.execute(query, (fid,))
        self.conn.commit()
        return self.cur.rowcount



class FeedbackApp:
    def __init__(self, root, db):
        self.root, self.db = root, db
        root.title("Course Feedback Management")
        root.geometry("1020x720")
        root.minsize(900, 600)
        root.resizable(True, True)

        self.var_feedback_id = tk.StringVar()
        self.var_reg_no = tk.StringVar()
        self.var_name = tk.StringVar()
        self.var_sem = tk.StringVar(value=SEMESTERS[0])
        self.var_course_code = tk.StringVar()
        self.var_course_name = tk.StringVar()
        self.var_rating = tk.IntVar(value=3)

        self.build_form()
        self.build_buttons()
        self.build_list()
        self.refresh_list()

    
    def build_form(self):
        f = tk.LabelFrame(self.root, text=" Feedback Details ", padx=10, pady=10)
        f.pack(fill="x", padx=12, pady=(12, 6))

        
        f.columnconfigure(1, weight=1)
        f.columnconfigure(3, weight=1)

        
        tk.Label(f, text="Feedback ID *").grid(row=0, column=0, sticky="w", pady=4)
        tk.Entry(f, textvariable=self.var_feedback_id).grid(row=0, column=1, sticky="ew", padx=(4, 16), pady=4)

        tk.Label(f, text="Registration Number *").grid(row=0, column=2, sticky="w", pady=4)
        tk.Entry(f, textvariable=self.var_reg_no).grid(row=0, column=3, sticky="ew", padx=(4, 4), pady=4)

        
        tk.Label(f, text="Name *").grid(row=1, column=0, sticky="w", pady=4)
        tk.Entry(f, textvariable=self.var_name).grid(row=1, column=1, sticky="ew", padx=(4, 16), pady=4)

        tk.Label(f, text="Semester *").grid(row=1, column=2, sticky="w", pady=4)
        self.opt_sem = tk.OptionMenu(
            f, self.var_sem, *SEMESTERS, command=self.on_semester_change
        )
        self.opt_sem.config(width=20)
        self.opt_sem.grid(row=1, column=3, sticky="ew", padx=(4, 4), pady=4)

        
        initial_codes = list(SEMESTER_COURSES[self.var_sem.get()].keys())
        tk.Label(f, text="Course Code *").grid(row=2, column=0, sticky="w", pady=4)
        self.cb_course_code = ttk.Combobox(
            f, textvariable=self.var_course_code, values=initial_codes, state="readonly"
        )
        self.cb_course_code.grid(row=2, column=1, sticky="ew", padx=(4, 16), pady=4)
        self.cb_course_code.bind("<<ComboboxSelected>>", self.on_course_selected)

        tk.Label(f, text="Course Name").grid(row=2, column=2, sticky="w", pady=4)
        tk.Entry(f, textvariable=self.var_course_name).grid(row=2, column=3, sticky="ew", padx=(4, 4), pady=4)

        
        tk.Label(f, text="Rating").grid(row=3, column=0, sticky="w", pady=4)
        rf = tk.Frame(f)
        rf.grid(row=3, column=1, columnspan=3, sticky="w", pady=4)
        for text, val in RATINGS:
            tk.Radiobutton(rf, text=text, variable=self.var_rating,
                           value=val).pack(side="left", padx=6)

        
        tk.Label(f, text="Comments *").grid(row=4, column=0, sticky="nw", pady=4)
        self.txt_comments = tk.Text(f, height=4)
        self.txt_comments.grid(row=4, column=1, columnspan=3, sticky="ew", padx=(4, 4), pady=4)

    def on_semester_change(self, selected_sem=None):
        sem = selected_sem or self.var_sem.get()
        codes = list(SEMESTER_COURSES.get(sem, {}).keys())
        self.cb_course_code["values"] = codes
        self.var_course_code.set("")
        self.cb_course_code.set("")
        self.var_course_name.set("")
        print("Semester changed to:", sem, "-> Loaded", len(codes), "courses into dropdown.")

    def on_course_selected(self, _event=None):
        code = self.var_course_code.get().strip()
        course_name = ALL_COURSES.get(code, "")
        if course_name:
            self.var_course_name.set(course_name)
            print("Selected Course Code:", code, "-> Auto-filled Course Name:", course_name)

    def build_buttons(self):
        bf = tk.Frame(self.root)
        bf.pack(fill="x", padx=12, pady=6)
        buttons = [("Add", self.add), ("Search by ID", self.search),
                   ("Update", self.update), ("Delete", self.delete),
                   ("Show All", self.refresh_list), ("Clear", self.clear)]
        for i, (t, cmd) in enumerate(buttons):
            bf.columnconfigure(i, weight=1)
            tk.Button(bf, text=t, command=cmd).grid(row=0, column=i, padx=3, sticky="ew")

    def build_list(self):
        lf = tk.LabelFrame(self.root, text=" All Feedback Records ", padx=8, pady=8)
        lf.pack(fill="both", expand=True, padx=12, pady=(6, 12))

        
        header = "%-12s   |   %-16s   |   %-18s   |   %-12s   |   %-12s   |   %-38s   |   %-8s   |   %s" % (
            "Feedback ID", "Reg. Number", "Student Name", "Semester", "Course Code", "Course Name", "Rating", "Comments"
        )
        lbl_header = tk.Label(lf, text=header, font=("Courier", 9, "bold"), anchor="w")
        lbl_header.pack(fill="x", padx=2, pady=(0, 4))

        self.listbox = tk.Listbox(lf, font=("Courier", 9), height=12)
        sb_y = tk.Scrollbar(lf, orient="vertical", command=self.listbox.yview)
        sb_x = tk.Scrollbar(lf, orient="horizontal", command=self.listbox.xview)
        self.listbox.config(yscrollcommand=sb_y.set, xscrollcommand=sb_x.set)
        sb_y.pack(side="right", fill="y")
        sb_x.pack(side="bottom", fill="x")
        self.listbox.pack(fill="both", expand=True)
        self.listbox.bind("<<ListboxSelect>>", self.on_select)
        self.rows = []

    # ---- helpers
    def validate(self):
        if not self.var_feedback_id.get().strip():
            print("Validation Error: Feedback ID is required.")
            messagebox.showwarning("Validation", "Feedback ID is required.")
            return False
        if len(self.var_feedback_id.get().strip()) > 15:
            print("Validation Error: Feedback ID cannot exceed 15 characters.")
            messagebox.showwarning("Validation", "Feedback ID cannot exceed 15 characters.")
            return False
        if not self.var_reg_no.get().strip():
            print("Validation Error: Registration Number is required.")
            messagebox.showwarning("Validation", "Registration Number is required.")
            return False
        if len(self.var_reg_no.get().strip()) > 20:
            print("Validation Error: Registration Number cannot exceed 20 characters.")
            messagebox.showwarning("Validation", "Registration Number cannot exceed 20 characters.")
            return False
        if not self.var_name.get().strip():
            print("Validation Error: Name is required.")
            messagebox.showwarning("Validation", "Name is required.")
            return False
        if len(self.var_name.get().strip()) > 50:
            print("Validation Error: Name cannot exceed 50 characters.")
            messagebox.showwarning("Validation", "Name cannot exceed 50 characters.")
            return False
        if not self.var_course_code.get().strip():
            print("Validation Error: Please select a Course Code.")
            messagebox.showwarning("Validation", "Please select a Course Code from the dropdown.")
            return False
        if len(self.var_course_name.get().strip()) > 100:
            print("Validation Error: Course Name cannot exceed 100 characters.")
            messagebox.showwarning("Validation", "Course Name cannot exceed 100 characters.")
            return False
        if not self.txt_comments.get("1.0", "end").strip():
            print("Validation Error: Comments cannot be empty.")
            messagebox.showwarning("Validation", "Comments cannot be empty.")
            return False
        return True

    def read_form(self):
        return (self.var_feedback_id.get().strip(),
                self.var_reg_no.get().strip(),
                self.var_name.get().strip(),
                self.var_sem.get().strip(),
                self.var_course_code.get().strip(),
                self.var_course_name.get().strip(),
                self.var_rating.get(),
                self.txt_comments.get("1.0", "end").strip())

    def fill_form(self, rec):
        self.var_feedback_id.set(rec[0])
        self.var_reg_no.set(rec[1])
        self.var_name.set(rec[2])
        sem = rec[3] or SEMESTERS[0]
        self.var_sem.set(sem)
        
        codes = list(SEMESTER_COURSES.get(sem, {}).keys())
        self.cb_course_code["values"] = codes
        code = rec[4] or ""
        self.var_course_code.set(code)
        self.cb_course_code.set(code)
        self.var_course_name.set(rec[5] or "")
        self.var_rating.set(rec[6] if rec[6] is not None else 3)
        self.txt_comments.delete("1.0", "end")
        self.txt_comments.insert("1.0", rec[7] or "")

    def clear(self):
        self.var_feedback_id.set("")
        self.var_reg_no.set("")
        self.var_name.set("")
        self.var_sem.set(SEMESTERS[0])
        self.cb_course_code["values"] = list(SEMESTER_COURSES[SEMESTERS[0]].keys())
        self.var_course_code.set("")
        self.cb_course_code.set("")
        self.var_course_name.set("")
        self.var_rating.set(3)
        self.txt_comments.delete("1.0", "end")
        self.listbox.selection_clear(0, "end")
        print("Form cleared.")

    def refresh_list(self):
        self.listbox.delete(0, "end")
        self.rows = self.db.all()
        print("--- All Feedback Records (Total: " + str(len(self.rows)) + ") ---")
        for r in self.rows:
            comment = str(r[7]).replace("\n", " ")
            comment = comment[:30] + ("..." if len(comment) > 30 else "")
            rating_str = str(r[6]) + "/5"
            row_str = "%-12s   |   %-16s   |   %-18s   |   %-12s   |   %-12s   |   %-38s   |   %-8s   |   %s" % (
                str(r[0]), str(r[1]), str(r[2]), str(r[3] or ""),
                str(r[4] or ""), str(r[5] or ""), rating_str, comment
            )
            self.listbox.insert("end", row_str)
            print("ID:", r[0], "| Reg No:", r[1], "| Name:", r[2], "| Sem:", r[3], "| Course:", r[4], r[5], "| Rating:", r[6], "| Comments:", comment)

    def on_select(self, _event):
        sel = self.listbox.curselection()
        if sel:
            self.fill_form(self.rows[sel[0]])

    
    def add(self):
        if not self.validate():
            return
        rec = self.read_form()
        try:
            self.db.add(rec)
            print("Success: Feedback added for Feedback ID:", rec[0])
            messagebox.showinfo("Success", "Feedback added.")
            self.refresh_list()
            self.clear()
        except Error as e:
            print("Database Error on add:", e)
            if e.errno == 1062:
                messagebox.showerror("Duplicate", "This Feedback ID already exists.")
            else:
                messagebox.showerror("Database Error", str(e))

    def search(self):
        fid = self.var_feedback_id.get().strip()
        reg = self.var_reg_no.get().strip()
        if not fid and not reg:
            print("Validation Warning: Enter a Feedback ID or Registration Number to search.")
            messagebox.showwarning("Validation", "Enter a Feedback ID or Registration Number to search.")
            return
        try:
            if fid:
                rec = self.db.get(fid)
                search_term = fid
            else:
                rec = self.db.get_by_reg(reg)
                search_term = reg
        except Error as e:
            print("Database Error on search:", e)
            messagebox.showerror("Database Error", str(e))
            return
        if rec is None:
            print("Search Result: No record found for:", search_term)
            messagebox.showinfo("Not Found", "No record found with ID / Reg Number '" + search_term + "'.")
            return
        print("Search Result: Record found:", rec)
        self.fill_form(rec)
        for i, r in enumerate(self.rows):       
            if str(r[0]) == str(rec[0]):
                self.listbox.selection_clear(0, "end")
                self.listbox.selection_set(i)
                self.listbox.see(i)
                break

    def update(self):
        if not self.validate():
            return
        rec = self.read_form()
        fid = rec[0]
        try:
            if self.db.update(rec) == 0:
                print("Update Result: No record with Feedback ID (or nothing changed):", fid)
                messagebox.showinfo("Not Found",
                                    "No record with that Feedback ID (or nothing changed).")
                return
            print("Success: Feedback updated for Feedback ID:", fid)
            messagebox.showinfo("Success", "Feedback updated.")
            self.refresh_list()
        except Error as e:
            print("Database Error on update:", e)
            messagebox.showerror("Database Error", str(e))

    def delete(self):
        fid = self.var_feedback_id.get().strip()
        if not fid:
            print("Validation Warning: Enter or select a Feedback ID.")
            messagebox.showwarning("Validation", "Enter or select a Feedback ID to delete.")
            return
        if not messagebox.askyesno("Confirm", "Delete feedback with ID '" + fid + "'?"):
            return
        try:
            if self.db.delete(fid) == 0:
                print("Delete Result: No record with Feedback ID:", fid)
                messagebox.showinfo("Not Found", "No record with Feedback ID '" + fid + "'.")
                return
            print("Success: Feedback deleted for Feedback ID:", fid)
            messagebox.showinfo("Success", "Feedback deleted.")
            self.refresh_list()
            self.clear()
        except Error as e:
            print("Database Error on delete:", e)
            messagebox.showerror("Database Error", str(e))



if __name__ == "__main__":
    root = tk.Tk()
    try:
        database = Database()
        print("Database connection established successfully.")
    except Error as err:
        print("Could not connect to MySQL:", err)
        messagebox.showerror("Connection Failed",
                             "Could not connect to MySQL:\n" + str(err))
        root.destroy()
    else:
        FeedbackApp(root, database)
        root.mainloop()
