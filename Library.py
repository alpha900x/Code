#sample library data
lib_data={
    "person1":["book1","book2","book5"],
    "person2":["book1","book2","book3","book4"],
    "person3":["book5","book3"],
    "person4":["book1","book2","book4"],
    "person5":["book2"],
    "person6":[]
    }
def avg_books_borrowed(lib_data):
    total_books = sum(len(books) for books in lib_data.values())
    total_people = len(lib_data)
    if total_people == 0:
        return 0 
    return  total_books/total_people

def book_count(lib_data):
    book_count={}
    for books in lib_data.values():
        for book in books:
            if book in book_count:
                book_count[book]+=1
            else:
                book_count[book]=1
    return book_count

def most_least_borrowed_book(lib_data):
    borrow_count = book_count(lib_data);
    if not borrow_count:
        return None,None    
    max_borrowed = max(borrow_count.values())
    min_borrowed = min(borrow_count.values())
    
    least_borrowed_book = [book for book,count in borrow_count.items() if count == min_borrowed]
    most_borrowed_book = [book for book,count in borrow_count.items() if count == max_borrowed]

    return most_borrowed_book,least_borrowed_book

def zero_book_members(lib_data):
    return sum(1 for books in lib_data.values() if len(books)==0)

def mode_borrow_count(lib_data):
    borrow_count = book_count(lib_data);
    if not borrow_count:
        return None,None 
    count_freq={}
    for count in borrow_count.values():
        if count in count_freq:
            count_freq[count]+=1
        else:
            count_freq[count]=1
    max_freq = max(count_freq.values())
    modes = [count for count,freq in count_freq.items() if freq == max_freq]
    mode_books = [book for book,count in borrow_count.items() if count in modes]
    return modes,mode_books

avg = avg_books_borrowed(lib_data)
print(f"Average number of books borrowed per person: {avg:.2f}.\n")


book_counts=book_count(lib_data)
print(f"Book borrow count: {book_counts}.\n")

most_borrowed,least_borrowed = most_least_borrowed_book(lib_data)
print(f"Least borrowed book: {least_borrowed}.\n")
print(f"Most borrowed book: {most_borrowed}.\n")

zero_members = zero_book_members(lib_data)
print(f"Members with zero books borrowed: {zero_members}.\n")

modes,mode_books = mode_borrow_count(lib_data)
print(f"Mode of borrow counts: {modes}.\n")
print(f"Most frequently borrowed book according to mode: {mode_books}.\n")





