#!/bin/bash

# Ensure the script is run as root
if [ "$EUID" -ne 0 ]; then
    echo "Please run this script as root."
    exit 1
fi

# Prompt for a unique group name
while true; do
    read -p "Enter a new group name: " groupname
    if getent group "$groupname" > /dev/null; then
        echo "Group '$groupname' already exists. Try another name."
    else
        break
    fi
done
# Prompt for a unique username
while true; do
    read -p "Enter a new username: " username
    if getent passwd "$username" > /dev/null; then
        echo "User '$username' already exists. Try another name."
    else
        break
    fi
done
# Create the group
groupadd "$groupname"
echo "Group '$groupname' created."

# Create the user with Bash shell and assign to group
useradd -m -s /bin/bash -g "$groupname" "$username"
echo "User '$username' created and added to group '$groupname'."
# Set password for the user
while true; do
    read -s -p "Enter password for $username: " userpass
    echo
    read -s -p "Confirm password: " userpass2
    echo
    if [ "$userpass" == "$userpass2" ]; then
        echo "$username:$userpass" | chpasswd
        echo "Password set for user '$username'."
        break
    else
        echo "Passwords do not match. Try again."
    fi
done
# Create directory at root with same name as user
userdir="/$username"
mkdir -p "$userdir"
echo "Directory '$userdir' created."
# Set ownership to user and group
chown "$username":"$groupname" "$userdir"

# Set full permissions for user and group
chmod 770 "$userdir"

# Ensure only owner can delete files (sticky bit)
chmod +t "$userdir"

echo "Ownership and permissions set for '$userdir'."
