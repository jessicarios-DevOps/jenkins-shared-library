def call(String imageName, String tag = 'latest') {
    echo '📤 Fazendo push da imagem para Docker Hub...'
    withCredentials([usernamePassword(credentialsId: 'docker-hub-credentials', 
                                     usernameVariable: 'DOCKER_USER', 
                                     passwordVariable: 'DOCKER_PASS')]) {
        sh """
            echo \$DOCKER_PASS | docker login -u \$DOCKER_USER --password-stdin
            docker push ${imageName}:${tag}
            if [ "${tag}" != "latest" ]; then
                docker tag ${imageName}:${tag} ${imageName}:latest
                docker push ${imageName}:latest
            fi
        """
    }
}
