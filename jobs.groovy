
pipelineJob('Linux-Pipeline') {
    description('Linux, Git and System Information Pipeline')

    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url('https://github.com/Rita-tech-ally/DSL_job.git')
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
