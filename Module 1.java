public void enqueue(Patient p) {
    if (size == data.length) grow();

    int rear = (front + size) % data.length;
    data[rear] = p;
    size++;
}

public Patient dequeue() {
    if (isEmpty()) return null;

    Patient p = data[front];
    data[front] = null;
    front = (front + 1) % data.length;
    size--;

    return p;
}

public Patient callNext() {
    inConsultation = dequeue();
    return inConsultation;
}