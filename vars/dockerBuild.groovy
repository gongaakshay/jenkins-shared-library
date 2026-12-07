def call(String image, String dockerfile = 'Dockerfile') {
    sh "docker build -f '${dockerfile}' -t '${image}' ."
}
