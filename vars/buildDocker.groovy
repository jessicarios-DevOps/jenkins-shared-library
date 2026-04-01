def call(String imageName, String tag = 'latest') {
    echo "🐳 Construindo imagem Docker ${imageName}:${tag}"
    sh "docker build -t ${imageName}:${tag} ."
}
