
// Wait = patients ahead x avg minutes
int estimatedWait(int patientsAhead) {
    return patientsAhead * avgConsultMinutes;
}

// Total work = patients x avg minutes
int totalWorkMinutes(int patientsInQueue) {
    return patientsInQueue * avgConsultMinutes;
}

// Doctors = total min / session min, rounded up
int doctorsNeeded(int patientsInQueue) {
    int total = totalWorkMinutes(patientsInQueue);

    return (total + sessionMinutes - 1)
            / sessionMinutes;
}

// Example: 60 patients, 6 min, 180 min session
// 60 * 6 = 360 min -> 360 / 180 = 2 doctors