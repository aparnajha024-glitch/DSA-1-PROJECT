import java.util.*;

public class CareQY {

    // Patient class
    static class Patient {
        int tokenNo;
        String name;

        Patient(int tokenNo, String name) {
            this.tokenNo = tokenNo;
            this.name = name;
        }

        int getTokenNo() {
            return tokenNo;
        }

        public String toString() {
            return "Token: A-" + tokenNo + ", Name: " + name;
        }
    }

    // MODULE 1: Circular Queue
    static class PatientQueue {

        Patient[] data = new Patient[5];
        int front = 0;
        int size = 0;

        void grow() {
            Patient[] newData = new Patient[data.length * 2];

            for (int i = 0; i < size; i++) {
                newData[i] = data[(front + i) % data.length];
            }

            data = newData;
            front = 0;
        }

        boolean isEmpty() {
            return size == 0;
        }

        void enqueue(Patient p) {
            if (size == data.length) {
                grow();
            }

            int rear = (front + size) % data.length;
            data[rear] = p;
            size++;
        }

        Patient dequeue() {
            if (isEmpty()) {
                return null;
            }

            Patient p = data[front];
            data[front] = null;

            front = (front + 1) % data.length;
            size--;

            return p;
        }

        Patient callNext() {
            return dequeue();
        }

        void displayQueue() {
            for (int i = 0; i < size; i++) {
                System.out.println(
                    data[(front + i) % data.length]
                );
            }
        }
    }

    // MODULE 2: Merge Sort
    static void mergeSort(
        Patient[] a, Patient[] temp,
        int lo, int hi
    ) {
        if (lo >= hi) {
            return;
        }

        int mid = lo + (hi - lo) / 2;

        mergeSort(a, temp, lo, mid);
        mergeSort(a, temp, mid + 1, hi);

        merge(a, temp, lo, mid, hi);
    }

    static void merge(
        Patient[] a, Patient[] temp,
        int lo, int mid, int hi
    ) {
        int i = lo;
        int j = mid + 1;
        int k = lo;

        while (i <= mid && j <= hi) {
            if (a[i].getTokenNo() <= a[j].getTokenNo()) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = a[i++];
        }

        while (j <= hi) {
            temp[k++] = a[j++];
        }

        for (int x = lo; x <= hi; x++) {
            a[x] = temp[x];
        }
    }

    // Binary Search
    static int binarySearch(Patient[] a, int tokenNo) {

        int lo = 0;
        int hi = a.length - 1;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            int t = a[mid].getTokenNo();

            if (t == tokenNo) {
                return mid;
            } else if (t < tokenNo) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return -1;
    }

    // MODULE 3: Waiting Time and Doctor Planning
    static int avgConsultMinutes = 6;
    static int sessionMinutes = 180;

    static int estimatedWait(int patientsAhead) {
        return patientsAhead * avgConsultMinutes;
    }

    static int totalWorkMinutes(int patientsInQueue) {
        return patientsInQueue * avgConsultMinutes;
    }

    static int doctorsNeeded(int patientsInQueue) {

        int total = totalWorkMinutes(patientsInQueue);

        return (total + sessionMinutes - 1)
                / sessionMinutes;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // Module 1
        System.out.println("CARE QY HOSPITAL OPD");

        PatientQueue queue = new PatientQueue();

        queue.enqueue(new Patient(101, "Aparna"));
        queue.enqueue(new Patient(102, "Tejeswini"));
        queue.enqueue(new Patient(103, "Akash"));

        System.out.println("\nPatient Queue:");
        queue.displayQueue();

        System.out.println("\nCalling Next Patient:");
        System.out.println(queue.callNext());

        // Module 2
        Patient[] patients = {
            new Patient(103, "Akash"),
            new Patient(101, "Aparna"),
            new Patient(102, "Tejeswini")
        };

        Patient[] temp = new Patient[patients.length];

        mergeSort(patients, temp, 0, patients.length - 1);

        System.out.println("\nSorted Patient Records:");

        for (Patient p : patients) {
            System.out.println(p);
        }

        int result = binarySearch(patients, 102);

        if (result != -1) {
            System.out.println("\nPatient Found:");
            System.out.println(patients[result]);
        } else {
            System.out.println("Patient Not Found");
        }

        // Module 3
        System.out.println("\nWaiting Time:");

        System.out.println(
            "Estimated Wait: " + estimatedWait(3) + " minutes"
        );

        System.out.println(
            "Total Work: " + totalWorkMinutes(60) + " minutes"
        );

        System.out.println(
            "Doctors Needed: " + doctorsNeeded(60)
        );
    }
}