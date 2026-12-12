class Node:
    def __init__(self, data):
        self.data = data
        self.next = None

class LinkedList:
    def __init__(self):
        self.head = None

    def append(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            return
        temp = self.head
        while temp.next:
            temp = temp.next
        temp.next = new_node

    def display(self):
        temp = self.head
        result = []
        while temp:
            result.append(str(temp.data))
            temp = temp.next
        print(" -> ".join(result) if result else "Empty")

    # Q5: Concatenate
    def concatenate(self, other_list):
        if not self.head:
            self.head = other_list.head
            return
        temp = self.head
        while temp.next:
            temp = temp.next
        temp.next = other_list.head

    # Q7: Search - return position
    def search(self, value):
        temp = self.head
        position = 0
        while temp:
            if temp.data == value:
                return position
            temp = temp.next
            position += 1
        return -1

    # Q9: Remove at position
    def remove_at(self, position):
        if not self.head:
            return
        if position == 0:
            self.head = self.head.next
            return
        temp = self.head
        for _ in range(position - 1):
            if not temp.next:
                return
            temp = temp.next
        if temp.next:
            temp.next = temp.next.next

# Test
list1 = LinkedList()
for x in [1, 2, 3]: list1.append(x)
list2 = LinkedList()
for x in [4, 5]: list2.append(x)
list1.concatenate(list2)
list1.display()
print("Position of 4:", list1.search(4))
list1.remove_at(1)
list1.display()
