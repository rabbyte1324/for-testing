
# 🛠️ How to use MybatisMigration
* Use the tool "mybatis-migration".  
* Here are the setup instructions to get started.


# 📚 Table of Contents
1. 📥 Step 1. Prepare MybatisMigration
2. 📦 Step 2. Download MySQL Driver
3. 🛣️ Step 3. Set the Path
4. ⚠️ Step 4. Caution: Do not execute on environments other than local
5. 🚀 Step 5. Run Migrations


# ⚙️ How to setup and use MybatisMigration
### 📥 Step 1. Prepare MybatisMigration
1. Access the following URL:  
  [GitHub Mybatis Migrations Releases](https://github.com/mybatis/migrations/releases)

2. Click on the release version:  
  `mybatis-migrations-3.3.9`

3. Click to download the following file:  
  `mybatis-migrations-3.3.9-bundle.zip`

4. Extract the downloaded file.

### 📦 Step 2. Download MySQL Driver 
Mybatis-migration requires a driver to access the DB.

1. Go to the following URL:  
  [MySQL Connector](https://www.mysql.com/jp/products/connector/)

2. Click to download the JDBC Driver for MySQL (Connector/J).

3. Select "Platform Independent" under the "Select Operating System" option.

4. Download the zip or tar.gz file.

5. If prompted to log in or register, select "No Thanks" to start the download (you can register if you prefer).

6. After downloading, extract the file and find the "mysql-connector-java-x.x.xx.jar" file.

7. Move the jar file to the "lib" directory inside the folder downloaded in Step 1.

### 🛣️ Step 3. Set the Path 

The method will differ depending on whether you are using Mac or Linux, but the goal is just to set the path. Below is one example; adapt it to your environment.

1. Move the folder from Step 1 to the ~/ directory.

2. Set the path to the location where you moved the folder. 

    **For macOS**  
    ```bash
      # If using zsh login shell:
      vim ~/.zprofile

      # Add the following line to set the path:
      export PATH=/Users/${PC login username}/mybatis-migrations-3.3.9/bin:$PATH

      # Apply changes:
      source ~/.zprofile
    ```

    **For Linux (e.g., EC2)**
    ```bash
      # You can use .bashprofile if you prefer:
      vim ~/.bashrc

      # Add the following line to set the path:
      export PATH=/home/${PC login username}/mybatis-migrations-3.3.9/bin:$PATH

      # Apply changes:
      source ~/.bashrc
    ```

3. Verify the path is set correctly by running the following command:
   ```bash
   which migrate
   ```

   If the path is set correctly, it should return something like:
   ```
   /Users/${PC login username}/mybatis-migrations-3.3.9/bin/migrate
   ```

### ⚠️ Step 4. ★ Caution ★ Do not execute on environments other than local 
When you first join the development, the DB itself does not exist.  
At that point, you need to execute SQL to create the database.  
The SQL to create the database can be found in the following directories:

* Mini Job Match!  
  * `backend-api-training-intern/migration/mini-jobmatch/create_database.sql`

Execute the above SQL manually using a local GUI tool or from the command line.

### 🚀 Step 5. Run Migrations 
There may be multiple DBs, and connection information may vary.  
So, we have a set of migration directories and connection information for each DB.  
To make it easier to run the migration commands, we provide a shell script for bulk execution.

* Migration Directories List:
  * `backend-api-training-intern/migration/mini-jobmatch`

1. Create Connection Information  
  Run the following command to create a file that contains the connection information.
   ```bash
   MIGRATE_DB_HOST="your-db-host" MIGRATE_DB_PORT="your-db-port" MIGRATE_DB_USER="your-db-user" MIGRATE_DB_PASS="your-db-password" ./init_properties.sh
   ```

2. Run Migration Commands  
    ```bash
    # Check the migration status
    migrate status

    # Apply migrations up to the latest version
    migrate up

    # Verify the migration status again
    migrate status
    # The following 5 tables will be created successfully:
    # - changelog
    # - recruiter
    # - jobseeker
    # - project
    # - project_jobseeker
    
    # Apply one migration at a time (other options also available)
    # migrate up 1

    # Rollback migration (if necessary, but generally not recommended)
    # migrate down
    ```

ℹ️ Note: The "migrate down" command and similar commands can be used to roll back the migration, but it should generally not be used. It is intended to update the system to the latest state.
