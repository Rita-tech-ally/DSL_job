
pipelineJob('Linux-Pipeline') {
    description('Linux, Git and System Information Pipeline')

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
