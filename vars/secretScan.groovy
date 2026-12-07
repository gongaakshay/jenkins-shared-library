def call() {
    sh '''
        trivy fs --scanners secret \
          --skip-dirs .git \
          --exit-code 1 --timeout 10m .
    '''
}
