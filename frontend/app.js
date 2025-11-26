var app = angular.module('userApp', []);

app.controller('UserController', function($scope, $http) {

    const baseUrl = "http://localhost:8086/user"; // Change if using port 8080

    // Add user
    $scope.addUser = function() {
        $http.post(baseUrl, $scope.user)
        .then(function(response) {
            alert("User added successfully!");
            $scope.user = {};
            $scope.fetchUsers();
        }, function(error) {
            alert("Error adding user: " + error.data.message);
        });
    };

    // Update user
    $scope.updateUser = function() {
        const updateData = {
            name: $scope.updateName,
            password: $scope.updatePassword
        };
        $http.put(baseUrl + '/' + $scope.updateId, updateData)
        .then(function(response) {
            alert("User updated successfully!");
            $scope.fetchUsers();
        }, function(error) {
            alert("Error updating user: " + error.data.message);
        });
    };

    // Delete user
    $scope.deleteUser = function() {
        $http.delete(baseUrl + '/' + $scope.deleteId)
        .then(function(response) {
            alert("User deleted successfully!");
            $scope.fetchUsers();
        }, function(error) {
            alert("Error deleting user: " + error.data.message);
        });
    };

    // Fetch all users
    $scope.fetchUsers = function() {
        $http.get(baseUrl)
        .then(function(response) {
            $scope.users = response.data;
        }, function(error) {
            alert("Error fetching users!");
        });
    };
});
