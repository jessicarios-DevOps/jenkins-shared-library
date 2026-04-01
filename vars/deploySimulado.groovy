def call(String ambiente, String versao) {
    echo "🚀 Deploy simulado para ambiente: ${ambiente} (versão ${versao})"
    
    if (ambiente == 'producao') {
        timeout(time: 10, unit: 'MINUTES') {
            input message: "Aprovar deploy em PRODUÇÃO?", 
                  ok: 'Sim, aprovar deploy',
                  submitter: 'admin'
        }
        echo "✅ Deploy em PRODUÇÃO APROVADO!"
    } else {
        echo "✅ Deploy simulado concluído para ${ambiente}"
    }
}
