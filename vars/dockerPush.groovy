def call(String image, String credentialsId) {
    withEnv(["PUSH_IMAGE=${image}"]) {
        withCredentials([usernamePassword(
            credentialsId: credentialsId,
            usernameVariable: 'DOCKER_USER',
            passwordVariable: 'DOCKER_TOKEN'
        )]) {
            sh '''
                set +x
                set -eu

                export DOCKER_CONFIG=$(mktemp -d)
                trap 'rm -rf "$DOCKER_CONFIG"' EXIT

                printf '%s' "$DOCKER_TOKEN" | \
                  docker login -u "$DOCKER_USER" \
                  --password-stdin

                for attempt in 1 2 3; do
                    if docker push "$PUSH_IMAGE"; then
                        exit 0
                    fi

                    echo "Push failed on attempt $attempt"

                    if [ "$attempt" -lt 3 ]; then
                        sleep 15
                    fi
                done

                exit 1
            '''
        }
    }
}
