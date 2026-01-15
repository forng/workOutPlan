package com;

	public class Plan {
		private String name;
		private double militarypress;
		private double deadlift;
		private double benchpress;
		private double backsquat;
		private boolean week1;
		private boolean week2;
		private boolean week3;
		private boolean week4;
		public Plan(String name, double militarypress, double deadlift, double benchpress, double backsquat ,boolean week1 ,boolean week2 ,boolean week3 ,boolean week4) {
			super();
			this.name = name;
			this.militarypress = militarypress;
			this.deadlift = deadlift;
			this.benchpress = benchpress;
			this.backsquat = backsquat;
			this.week1 = week1;
			this.week2 = week2;
			this.week3 = week3;
			this.week4 = week4;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public double getMilitarypress() {
			return militarypress;
		}
		public void setMilitarypress(double militarypress) {
			this.militarypress = militarypress;
		}
		public double getDeadlift() {
			return deadlift;
		}
		public void setDeadlift(double deadlift) {
			this.deadlift = deadlift;
		}
		public double getBenchpress() {
			return benchpress;
		}
		public void setBenchpress(double benchpress) {
			this.benchpress = benchpress;
		}
		public double getBacksquat() {
			return backsquat;
		}
		public void setBacksquat(double backsquat) {
			this.backsquat = backsquat;
		}
		public boolean isWeek1() {
			return week1;
		}
		public void setWeek1(boolean week1) {
			this.week1 = week1;
		}
		public boolean isWeek2() {
			return week2;
		}
		public void setWeek2(boolean week2) {
			this.week2 = week2;
		}
		public boolean isWeek3() {
			return week3;
		}
		public void setWeek3(boolean week3) {
			this.week3 = week3;
		}
		public boolean isWeek4() {
			return week4;
		}
		public void setWeek4(boolean week4) {
			this.week4 = week4;
		}
		
}
