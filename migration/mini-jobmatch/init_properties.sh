#!/bin/bash

echo "- | Start | ----------------------------------------------";
echo "- | I will check if the necessary environment variables are set | ----------------------";

# Environment variable check
if [ -z $MIGRATE_DB_HOST ] || [ -z $MIGRATE_DB_PORT ] || [ -z $MIGRATE_DB_USER ] || [ -z $MIGRATE_DB_PASS ];then
  echo "- | Failed | ----------------------------------------------";
  echo 'Please set the necessary environment variables to run the script'
  echo 'Environment Variable 1 - MIGRATE_DB_HOST'
  echo 'Environment Variable 2 - MIGRATE_DB_PORT'
  echo 'Environment Variable 3 - MIGRATE_DB_USER'
  echo 'Environment Variable 4 - MIGRATE_DB_PASS'
  echo "-----------------------------------------------------------";
  exit 1
fi

# Output of used environment variables
echo "- | I will use the following DB connection information to set up | ----------------------";
echo $MIGRATE_DB_HOST
echo $MIGRATE_DB_PORT
echo $MIGRATE_DB_USER
echo $MIGRATE_DB_PASS
echo "-----------------------------------------------------------";

# Execute initialization process of the script
SCRIPT_DIR=$(cd $(dirname $0); pwd)
cd $SCRIPT_DIR

# Create property file
DATABASE_NAME=mini_jobmatch
echo "- | I will create the property file | ----------------------";
echo ${DATABASE_NAME}
sed -e "s|\${dbname}|${DATABASE_NAME}|g" \
    -e "s|\${dbhost}|${MIGRATE_DB_HOST}|g" \
    -e "s|\${dbport}|${MIGRATE_DB_PORT}|g" \
    -e "s|\${dbuser}|${MIGRATE_DB_USER}|g" \
    -e "s|\${dbpass}|${MIGRATE_DB_PASS}|g" \
    ${SCRIPT_DIR}/environments/development.properties.sample > ${SCRIPT_DIR}/environments/development.properties
echo "-----------------------------------------------------------";
