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
