package com.sanvi.projects;

public class Task {
        private String name;
        private String description;
        private String dueDate;
        private String status;

        public Task(String name, String description, String dueDate, String status) {
                this.name = name;
                this.description = description;
                this.dueDate = dueDate;
                this.status = status;
        }

        public String getName() {
                return name;
        }

        public String getDescription() {
                return description;
        }

        public String getDueDate() {
                return dueDate;
        }

        public String getStatus() {
                return status;
        }

        public void setName(String name) {
                this.name = name;
        }

        public void setDescription(String description) {
                this.description = description;
        }

        public void setDueDate(String dueDate) {
                this.dueDate = dueDate;
        }

        public void setStatus(String status) {
                this.status = status;
        }

        @Override
        public String toString() {
                return name + " (" + dueDate + ") - " + status;
        }
}
