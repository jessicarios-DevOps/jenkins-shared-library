def call() {
    echo '🔨 Executando build Maven...'
    sh 'mvn -B -DskipTests clean package'
}
