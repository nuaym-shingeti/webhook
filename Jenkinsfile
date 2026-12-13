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

    stage('Test'){
      steps{
        echo 'Executing automated tests'
        bat 'java -cp . appTest'
      }
    }

    stage('Running Application'){
      steps{
        echo 'Running java application'
        bat 'java -cp . app'
      }
    }
  }

    post{
      success{
        echo 'Pipeline Successful'
      }
      failure{
        echo 'Pipeline failed'
      }
    }
  
}
