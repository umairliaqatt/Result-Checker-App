// Result Checker - practice mobile app with sample data
// Muhammad Umair Liaqat | 2023-uam-4662 | 7th Semester
// BS Computer Science (Data Science), MNS University of Agriculture, Multan

import 'dart:math';
import 'package:flutter/material.dart';

void main() => runApp(const ResultCheckerApp());

class Student {
  final int roll;
  final String name;
  final String father;
  final List<List<int>> marks; // [semester][subject]
  Student(this.roll, this.name, this.father, this.marks);
}

const subjects = [
  'Programming Fundamentals',
  'Data Structures',
  'Database Systems',
  'Operating Systems',
  'Computer Networks',
  'Statistics',
];

const semesters = [
  'Semester 1', 'Semester 2', 'Semester 3', 'Semester 4',
  'Semester 5', 'Semester 6', 'Semester 7', 'Semester 8',
];

List<Student> buildSampleData() {
  const names = [
    'Muhammad Umair Liaqat', 'Ali Hassan', 'Fatima Noor', 'Ahmed Raza',
    'Ayesha Khan', 'Usman Tariq', 'Hira Shahid', 'Bilal Ahmed',
    'Maryam Aslam', 'Hamza Iqbal', 'Zainab Tariq', 'Omar Farooq',
    'Iqra Bibi', 'Shahzaib Ali', 'Mahnoor Fatima', 'Talha Mehmood',
    'Areeba Khan', 'Danish Ali', 'Sana Javed', 'Waqas Ahmad',
    'Noor ul Ain', 'Arslan Haider', 'Rabia Saeed', 'Fahad Mustafa',
    'Laiba Noor', 'Hassan Raza', 'Amna Tariq', 'Shayan Ali',
    'Eman Fatima', 'Kashif Mehmood',
  ];
  const fathers = [
    'Muhammad Liaqat', 'Hassan Din', 'Noor Muhammad', 'Raza Ahmad',
    'Imran Khan', 'Tariq Mehmood', 'Shahid Iqbal', 'Ahmed Din',
    'Aslam Pervez', 'Iqbal Hussain', 'Tariq Aziz', 'Farooq Ahmad',
    'Muhammad Ramzan', 'Ali Nawaz', 'Fatima Bibi', 'Mehmood Ahmad',
    'Khan Muhammad', 'Ali Raza', 'Javed Iqbal', 'Ahmad Yar',
    'Muhammad Sharif', 'Haider Ali', 'Saeed Ahmad', 'Mustafa Kamal',
    'Noor Din', 'Raza Hussain', 'Tariq Javed', 'Ali Hassan',
    'Fatima Zahra', 'Mehmood Khan',
  ];
  final rnd = Random(4662);
  return List.generate(names.length, (i) {
    final ability = 55 + rnd.nextInt(42);
    final marks = List.generate(8, (sem) => List.generate(6, (sub) {
          final m = ability + rnd.nextInt(21) - 10 + (sem > 4 ? 3 : 0);
          return m.clamp(28, 99);
        }));
    return Student(i + 1, names[i], fathers[i], marks);
  });
}

String gradeOf(int m) {
  if (m >= 85) return 'A';
  if (m >= 80) return 'A-';
  if (m >= 75) return 'B+';
  if (m >= 70) return 'B';
  if (m >= 65) return 'B-';
  if (m >= 60) return 'C+';
  if (m >= 55) return 'C';
  if (m >= 50) return 'D';
  return 'F';
}

double pointsOf(int m) {
  if (m >= 85) return 4.0;
  if (m >= 80) return 3.7;
  if (m >= 75) return 3.3;
  if (m >= 70) return 3.0;
  if (m >= 65) return 2.7;
  if (m >= 60) return 2.3;
  if (m >= 55) return 2.0;
  if (m >= 50) return 1.0;
  return 0.0;
}

class ResultCheckerApp extends StatelessWidget {
  const ResultCheckerApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Result Checker',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.blue),
        useMaterial3: true,
      ),
      home: const HomePage(),
    );
  }
}

class HomePage extends StatefulWidget {
  const HomePage({super.key});

  @override
  State<HomePage> createState() => _HomePageState();
}

class _HomePageState extends State<HomePage> {
  final students = buildSampleData();
  int selectedRoll = 1;
  int selectedSemester = 6; // Semester 7
  int tab = 0;
  bool showResult = true;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: const Color(0xFFE3F2FD),
      appBar: AppBar(
        backgroundColor: const Color(0xFF1565C0),
        title: const Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text('Result Checker',
                style: TextStyle(color: Colors.white, fontWeight: FontWeight.bold)),
            Text('MNS University of Agriculture, Multan',
                style: TextStyle(color: Color(0xFFBBDEFB), fontSize: 12)),
          ],
        ),
      ),
      body: tab == 0
          ? resultPage()
          : tab == 1
              ? toppersPage()
              : aboutPage(),
      bottomNavigationBar: NavigationBar(
        selectedIndex: tab,
        onDestinationSelected: (i) => setState(() => tab = i),
        destinations: const [
          NavigationDestination(icon: Icon(Icons.school), label: 'Check Result'),
          NavigationDestination(icon: Icon(Icons.emoji_events), label: 'Toppers'),
          NavigationDestination(icon: Icon(Icons.info), label: 'About'),
        ],
      ),
    );
  }

  Widget resultPage() {
    final student = students[selectedRoll - 1];
    final marks = student.marks[selectedSemester];
    final total = marks.reduce((a, b) => a + b);
    final percentage = total / 6;
    final gpa = marks.map(pointsOf).reduce((a, b) => a + b) / 6;
    final passed = marks.every((m) => m >= 50);

    return ListView(
      padding: const EdgeInsets.all(14),
      children: [
        Card(
          child: Padding(
            padding: const EdgeInsets.all(16),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                const Text('Please select Roll No.',
                    style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: Color(0xFF1565C0))),
                DropdownButton<int>(
                  value: selectedRoll,
                  isExpanded: true,
                  items: students
                      .map((s) => DropdownMenuItem(
                          value: s.roll, child: Text('Roll No ${s.roll} - ${s.name}')))
                      .toList(),
                  onChanged: (v) => setState(() {
                    selectedRoll = v!;
                    showResult = false;
                  }),
                ),
                const SizedBox(height: 12),
                const Text('Please select Semester',
                    style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold, color: Color(0xFF1565C0))),
                DropdownButton<int>(
                  value: selectedSemester,
                  isExpanded: true,
                  items: List.generate(8,
                      (i) => DropdownMenuItem(value: i, child: Text(semesters[i]))),
                  onChanged: (v) => setState(() {
                    selectedSemester = v!;
                    showResult = false;
                  }),
                ),
                const SizedBox(height: 16),
                SizedBox(
                  width: double.infinity,
                  height: 52,
                  child: ElevatedButton(
                    style: ElevatedButton.styleFrom(
                        backgroundColor: const Color(0xFF2E7D32),
                        foregroundColor: Colors.white),
                    onPressed: () => setState(() => showResult = true),
                    child: const Text('CHECK RESULT',
                        style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold)),
                  ),
                ),
              ],
            ),
          ),
        ),
        if (showResult) ...[
          Card(
            color: const Color(0xFF1565C0),
            child: Padding(
              padding: const EdgeInsets.all(16),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text(student.name,
                      style: const TextStyle(
                          color: Colors.white, fontSize: 20, fontWeight: FontWeight.bold)),
                  Text('Roll No: 2023-uam-${4661 + student.roll}   |   ${semesters[selectedSemester]}',
                      style: const TextStyle(color: Color(0xFFBBDEFB))),
                  Text('Father: ${student.father}',
                      style: const TextStyle(color: Colors.white)),
                  const Text('BS Computer Science (Data Science)',
                      style: TextStyle(color: Color(0xFFBBDEFB), fontSize: 13)),
                ],
              ),
            ),
          ),
          Card(
            child: Padding(
              padding: const EdgeInsets.all(16),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  const Text('Subject-wise Marks (out of 100)',
                      style: TextStyle(
                          fontSize: 16, fontWeight: FontWeight.bold, color: Color(0xFF1565C0))),
                  ...List.generate(6, (i) {
                    final m = marks[i];
                    return Padding(
                      padding: const EdgeInsets.symmetric(vertical: 7),
                      child: Row(
                        children: [
                          Expanded(child: Text(subjects[i])),
                          Text('$m  ',
                              style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 15)),
                          Container(
                            padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 2),
                            decoration: BoxDecoration(
                              color: m >= 50
                                  ? const Color(0xFF2E7D32)
                                  : const Color(0xFFC62828),
                              borderRadius: BorderRadius.circular(8),
                            ),
                            child: Text(gradeOf(m),
                                style: const TextStyle(
                                    color: Colors.white, fontWeight: FontWeight.bold)),
                          ),
                        ],
                      ),
                    );
                  }),
                  const Divider(),
                  Text('Total: $total / 600      Percentage: ${percentage.toStringAsFixed(1)}%',
                      style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 15)),
                  Text('Semester GPA: ${gpa.toStringAsFixed(2)} / 4.00',
                      style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 15)),
                  const SizedBox(height: 6),
                  Text(passed ? 'Status: PASS' : 'Status: FAIL - repeat failed subject(s)',
                      style: TextStyle(
                          fontSize: 16,
                          fontWeight: FontWeight.bold,
                          color: passed
                              ? const Color(0xFF2E7D32)
                              : const Color(0xFFC62828))),
                ],
              ),
            ),
          ),
        ],
      ],
    );
  }

  Widget toppersPage() {
    final sorted = [...students]..sort((a, b) {
        final ta = a.marks[selectedSemester].reduce((x, y) => x + y);
        final tb = b.marks[selectedSemester].reduce((x, y) => x + y);
        return tb.compareTo(ta);
      });
    const medals = ['1st', '2nd', '3rd'];
    return ListView(
      padding: const EdgeInsets.all(14),
      children: [
        Card(
          child: Padding(
            padding: const EdgeInsets.all(16),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text('Top 10 Students - ${semesters[selectedSemester]}',
                    style: const TextStyle(
                        fontSize: 17, fontWeight: FontWeight.bold, color: Color(0xFF1565C0))),
                ...List.generate(10, (i) {
                  final s = sorted[i];
                  final total = s.marks[selectedSemester].reduce((a, b) => a + b);
                  final rank = i < 3 ? medals[i] : '${i + 1}th';
                  return Padding(
                    padding: const EdgeInsets.symmetric(vertical: 6),
                    child: Text(
                      '$rank   ${s.name}  (Roll ${s.roll})   -   ${(total / 6).toStringAsFixed(1)}%',
                      style: TextStyle(
                        fontWeight: i < 3 ? FontWeight.bold : FontWeight.normal,
                        color: i == 0 ? const Color(0xFFE67E00) : Colors.black87,
                      ),
                    ),
                  );
                }),
              ],
            ),
          ),
        ),
      ],
    );
  }

  Widget aboutPage() {
    return ListView(
      padding: const EdgeInsets.all(14),
      children: const [
        Card(
          child: Padding(
            padding: EdgeInsets.all(16),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text('About this app',
                    style: TextStyle(
                        fontSize: 18, fontWeight: FontWeight.bold, color: Color(0xFF1565C0))),
                SizedBox(height: 8),
                Text(
                  'This is a practice mobile app for checking semester results. '
                  'It contains sample data of 30 students (Roll No 1 to 30), 6 subjects '
                  'and 8 semesters. Select a roll number and semester, then tap CHECK RESULT '
                  'to see subject marks, grades, percentage, GPA and pass/fail status. '
                  'The Toppers tab shows the top 10 students of the selected semester.\n\n'
                  'Developed by: Muhammad Umair Liaqat\n'
                  'Roll No: 2023-uam-4662\n'
                  '7th Semester, BS Computer Science (Data Science)\n'
                  'Muhammad Nawaz Sharif University of Agriculture, Multan',
                ),
              ],
            ),
          ),
        ),
      ],
    );
  }
}
