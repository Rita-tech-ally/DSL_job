
job('Linux-Job') {
    description('Linux Commands Practice')

    steps {
        shell('''
            echo "Linux Job Started"
            whoami
            hostname
            date
        ''')
    }
}

job('Git-Job') {
    description('Git Commands Practice')

    steps {
        shell('''
            echo "Git Job Started"
            git --version
            pwd
        ''')
    }
}

job('System-Info') {
    description('System Information')

    steps {
        shell('''
            echo "System Information"
            uname -a
            df -h
            free -m
        ''')
    }
}

// Pipeline Job using Jenkinsfile from GitHub

pipelineJob('Linux-Pipeline') {
    description('Pipeline Job using GitHub Jenkinsfile')

    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url('https://github.com/YOUR-USERNAME/YOUR-REPO.git')
                        credentials('github-token')
                    }
                    branch('*/main')
                }
            }

            scriptPath('Jenkinsfile')
            lightweight()
        }
    }
}
