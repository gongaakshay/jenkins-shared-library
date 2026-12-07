def call(String image) {
    withEnv(["SCAN_IMAGE=${image}"]) {
        sh '''
            trivy image --image-src docker \
              --scanners vuln,secret \
              --severity HIGH,CRITICAL \
              --exit-code 1 --timeout 10m \
              "$SCAN_IMAGE"
        '''
    }
}
