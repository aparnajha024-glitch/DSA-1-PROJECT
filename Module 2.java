void mergeSort(Patient[] a, Patient[] t,
               int lo, int hi, Comparator<Patient> c) {

    if (lo >= hi) return;

    int mid = lo + (hi - lo) / 2;

    mergeSort(a, t, lo, mid, c);
    mergeSort(a, t, mid + 1, hi, c);

    merge(a, t, lo, mid, hi, c);
}

void merge(Patient[] a, Patient[] t, int lo,
           int mid, int hi, Comparator<Patient> c) {

    for (int k = lo; k <= hi; k++)
        t[k] = a[k];

    int i = lo, j = mid + 1;

    for (int k = lo; k <= hi; k++) {

        if (i > mid)
            a[k] = t[j++];

        else if (j > hi)
            a[k] = t[i++];

        else if (c.compare(t[j], t[i]) < 0)
            a[k] = t[j++];

        else
            a[k] = t[i++];
    }
}