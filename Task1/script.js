const SUBJECTS = ["Maths", "Python", "Java", "DSA", "DBMS"];

// Same as the Java class
class MarkStudent {
  constructor(id, name, marks) {
    this.id = id;
    this.name = name;
    this.marks = marks;
  }
  total() {
    return this.marks.reduce((sum, m) => sum + m, 0);
  }
  average() {
    return this.total() / 5;
  }
}

const students = []; // Java ArrayList = JavaScript array
const $ = (id) => document.getElementById(id);

// Create the 5 mark inputs
SUBJECTS.forEach((subject, i) => {
  $("subjects").insertAdjacentHTML("beforeend",
    `<label>${subject} <input type="number" id="mark${i}" min="0" max="100" required></label>`);
});

function addRow(parent, values, tag) {
  const row = parent.insertRow();
  values.forEach((value) => {
    const cell = document.createElement(tag);
    cell.textContent = value;
    row.appendChild(cell);
  });
}

// View students
function display(list) {
  $("rows").innerHTML = "";
  list.forEach((s) => addRow($("rows"), [s.id, s.name, ...s.marks, s.total(), s.average()], "td"));
}

// Add student
$("addForm").addEventListener("submit", (e) => {
  e.preventDefault();
  const marks = SUBJECTS.map((_, i) => Number($("mark" + i).value));
  const id = Number($("id").value);
  const name = $("name").value.trim();

  let error = "";
  if (!Number.isInteger(id) || id < 1) error = "ID must be a positive whole number.";
  else if (students.some((s) => s.id === id)) error = "ID already exists.";
  else if (!/^[A-Za-z][A-Za-z .]*$/.test(name)) error = "Name must contain letters only.";
  else if (marks.some((m) => !Number.isInteger(m) || m < 0 || m > 100)) error = "Marks must be from 0 to 100.";
  if (error) {
    $("message").textContent = error;
    return;
  }

  students.push(new MarkStudent(id, name, marks));
  e.target.reset();
  $("message").textContent = "Student added.";
  display(students);
});

// Search student by ID
$("searchForm").addEventListener("submit", (e) => {
  e.preventDefault();
  const id = Number($("searchId").value);
  const found = students.filter((s) => s.id === id);
  $("message").textContent = found.length ? "Student found." : "Student not found.";
  display(found);
});

$("viewAll").addEventListener("click", () => {
  $("message").textContent = "";
  display(students);
});

addRow($("head"), ["ID", "Name", ...SUBJECTS, "Total", "Average"], "th");