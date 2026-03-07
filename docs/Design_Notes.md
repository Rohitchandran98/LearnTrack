# Design Notes

These are my notes on some of the design decisions I made while building LearnTrack.
I am writing this to explain why I chose certain approaches over others.

---

## Why I Used ArrayList Instead of Array

When I started thinking about how to store students, courses and enrollments I had two
options - a regular array or an ArrayList. I went with ArrayList and I think it was
the right call for this kind of application.

The main problem with a regular array is that you have to decide the size upfront.
Something like `Student[] students = new Student[50]` means I am capping the system
at 50 students from the start. What if there are 51? The program breaks. What if there
are only 3? I am wasting memory holding 47 empty slots. You either guess too small or
too big and both are bad.

ArrayList does not have that problem. It starts small and grows automatically as you
add more items. Behind the scenes Java handles all the resizing so I do not have to
think about it. In a student management system where I have no idea how many students
will be added, this just makes more sense.

ArrayList also has useful methods built in like `add()`, `remove()`, `size()` and
iteration with a for-each loop. With a raw array I would have to write extra code to
do all of that manually. For example removing an element from an array means shifting
every element after it one position to the left. ArrayList handles that for me.

The only real downside of ArrayList is it uses slightly more memory than a plain array
and you can only store objects not primitives directly. But for this project that does
not matter at all. The benefits of flexibility and built-in methods far outweigh that.

---

## Where I Used Static Members and Why

I used static in two places in this project and both of them made sense for specific reasons.

**IdGenerator (util/IdGenerator.java)**

This is the clearest example of where static made sense. The job of IdGenerator is to
hand out unique IDs for students, courses and enrollments. I have three counters -
`studentIdCounter`, `courseIdCounter` and `enrollmentIdCounter` - all of which are static.

The reason is that these counters need to be shared across the entire application. If I
made them instance variables then every time someone called `new IdGenerator()` they would
get a fresh counter starting from 1 again. That would mean two students could end up with
the same ID which completely defeats the purpose.

By making the counters static there is only one copy of each counter no matter how many
times IdGenerator is referenced. The same goes for the methods like `getNextStudentId()` -
they are static so I can call them as `IdGenerator.getNextStudentId()` directly without
creating an object. This is actually the right pattern for a utility class. I also made
the constructor private so nobody can accidentally do `new IdGenerator()`.

**AppConstants and MenuOptions (constants/)**

All the constants in these two classes are `public static final`. Static here means they
belong to the class itself not to any instance. Final means the value can never change.
Together they give me a way to define things like menu option numbers and display strings
once and use them everywhere.

For example instead of writing `if (choice == 1)` throughout my code I write
`if (choice == MenuOptions.ADD_STUDENT)`. It reads better and if I ever need to change
what number corresponds to "add student" I change it in one place and it updates everywhere
automatically. Without static I would have to create a MenuOptions object just to access
these values which does not make sense for something that never changes.

---

## Where I Used Inheritance and What I Gained

I used inheritance with the `Person` and `Student` classes. `Student extends Person`
is the relationship, and it gave me a few clear benefits.

**What Person has:**
- `id`, `firstName`, `lastName`, `email`
- Getters and setters for all of those
- `getFullName()` method
- `toString()` method

**What Student adds on top:**
- `batch` and `active` fields
- Its own getters and setters for those
- A `display()` method for formatted output
- Overrides `toString()` to include student-specific info

Before I learned about inheritance my first instinct would have been to just create
a Student class with all six fields directly in it. That works, but imagine I now need
to add a `Trainer` class. Trainers also have an id, first name, last name and email.
Without inheritance I would copy and paste those same four fields and their getters/setters
into Trainer. Now I have duplicate code in two places and if I ever need to change how
email is stored or validated I need to update it in both classes and hope I do not forget one.

With inheritance, both Student and Trainer extend Person. The common fields live in Person
once. Any change to Person automatically applies to both. This is the DRY principle -
Don't Repeat Yourself.

I also used `super()` in the Student constructors to call the Person constructor instead
of re-setting the same fields manually. For example:

```java
public Student(int id, String firstName, String lastName, String email, String batch, boolean active) {
    super(id, firstName, lastName, email);  // Person handles its own fields
    this.batch = batch;
    this.active = active;
}
```

This keeps each class responsible for only its own fields. Person sets up person data,
Student sets up student-specific data. Clean separation.

The other thing inheritance gave me is that wherever the code expects a `Person` object
I can pass a `Student` instead and it just works. This is polymorphism - Student IS a Person.
I did not use this heavily in the current version but it opens the door for it. If I later
add a Trainer class and want to loop through all "people" in the system I can do that
without changing the existing code much.

Honestly the biggest gain was just cleaner, more organised code. Instead of one big
Student class handling everything, the responsibilities are split sensibly between
two classes that each do their own job well.
