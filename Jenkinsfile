pipeline{
  agent any

  stages{
    stage('Checkout'){
      steps{
        checkout scm
      }
    }

    stage('Build'){
      steps{
        echo 'Compiling Application'
        bat 'javac app.java appTest.java'
      }
    }

    stages('Test'){
      steps{
        echo 'Running automated cases'
        bat 'java -cp . app.java'
      }
    }

    stages('Running application'){
      steps{
        echo 'Running application'
        bat 'java -cp . appTest.java'
      }
    }
  }

  post{
    success{
      echo 'Pipeline suucessfull'
    }
    failure{
      echo 'Pipeline failed'
    }
  }
  
