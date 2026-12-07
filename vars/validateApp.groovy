def call(String image) {
    withEnv(["BUILDER_IMAGE=${image}"]) {
        sh '''
            docker build --pull --target builder \
              -t "$BUILDER_IMAGE" .

            docker run --rm "$BUILDER_IMAGE" \
              npm audit --omit=dev --audit-level=high
        '''
    }
}
