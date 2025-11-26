var app = angular.module('userApp', []);

app.controller('UserController', function($scope, $http) {
    $scope.users = [];
    $scope.user = {};
    $scope.updateId = '';
    $scope.updateName = '';
    $scope.updatePassword = '';
    $scope.deleteId = '';

    // Base URL for your Spring Boot backend
    var baseUrl = "http://localhost:8086/users";

    // Fetch all users
    $scope.fetchUsers = function() {
        $http.get(baseUrl)
            .then(function(response) {
                $scope.users = response.data;
            }, function(error) {
                console.error("Error fetching users:", error);
            });
    };

    // Add a new user
    $scope.addUser = function() {
        $http.post(baseUrl, $scope.user)
            .then(function(response) {
                $scope.fetchUsers();
                $scope.user = {}; // clear form
                alert("User added successfully!");
            }, function(error) {
                console.error("Error adding user:", error);
            });
    };

    // Update user
    $scope.updateUser = function() {
        if (!$scope.updateId) {
            alert("Please enter user ID to update!");
            return;
        }

        $http.put(baseUrl + "/" + $scope.updateId, {
            name: $scope.updateName,
            password: $scope.updatePassword
        }).then(function(response) {
            $scope.fetchUsers();
            $scope.updateId = '';
            $scope.updateName = '';
            $scope.updatePassword = '';
            alert("User updated successfully!");
        }, function(error) {
            console.error("Error updating user:", error);
        });
    };

    // Delete user
    $scope.deleteUser = function() {
        if (!$scope.deleteId) {
            alert("Please enter user ID to delete!");
            return;
        }

        $http.delete(baseUrl + "/" + $scope.deleteId)
            .then(function(response) {
                $scope.fetchUsers();
                $scope.deleteId = '';
                alert("User deleted successfully!");
            }, function(error) {
                console.error("Error deleting user:", error);
            });
    };

    // Load users on page load
    $scope.fetchUsers();
});
