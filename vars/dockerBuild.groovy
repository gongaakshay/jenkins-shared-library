def call(String image, String dockerfile = 'Dockerfile') {
    withEnv([
        "BUILD_IMAGE=${image}",
        "BUILD_DOCKERFILE=${dockerfile}"
    ]) {
        sh '''
            docker build \
              -f "$BUILD_DOCKERFILE" \
              -t "$BUILD_IMAGE" .
        '''
    }
}
