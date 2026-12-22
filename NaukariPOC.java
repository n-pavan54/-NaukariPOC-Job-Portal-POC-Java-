package com.POC;

import java.util.Scanner;

public class NaukariPOC {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Registration /Login");
		System.out.println("Enter Your UserName: ");
		String username = sc.next();
		System.out.println("Enter your Password: ");
		String password = sc.next();
		if (username.equals("Pavan") && password.equals("Pavan@123")) {
			System.out.println("Login Successful!!");

			System.out.println("Enter your profile completion!");
			double profileCompletion = sc.nextDouble();
			if (profileCompletion >= 90) {
				System.out.println("profile is strong!!");

				System.out.println("Lets start searching for the job right here:!");
				System.out.println("enter your skills:");
				String skills = sc.next();
				if (skills.equalsIgnoreCase("java") || skills.equalsIgnoreCase("python") || skills.equalsIgnoreCase("Mysql")
						|| skills.equalsIgnoreCase("Springboot")) {
					System.out.println("Skills are matched!");
					System.out.println("enter your experience:");
					int exp = sc.nextInt();
					if (exp >= 5) {
						System.out.println("good to go!");

						System.out.println("enter your expected salary:");
						double expectedsalary = sc.nextDouble();
						System.out.println("enter the offered salary is:");
						double offeredsal = sc.nextDouble();

						if (expectedsalary <= offeredsal) {
							System.out.println("eligible!");

							System.out.println("JOB APPLICATION ELIGIBILITY!!");
							System.out.println("Is your resume uploaded? (true/false)");
							boolean isResumeUploaded = sc.nextBoolean();
							if (isResumeUploaded) {
								System.out.println("allowed to apply");
								System.out.println("JOB CATEGORY SECTION");

								System.out.println("enter your role:");
								String role = sc.next();
								if (role.equalsIgnoreCase("IT")) {
									System.out.println("show software roles:");

									System.out.println("what is your status:");
									String status = sc.next();
									if (status.equalsIgnoreCase("Applied")) {
										System.out.println("under review");
									} else if (status.equalsIgnoreCase("Shortlisted")) {
										System.out.println("prepare for interview");
									} else if (status.equalsIgnoreCase("Rejected")) {
										System.out.println("apply for similar jobs");
									} else {
										System.out.println("No applicatons yet recieved!");

									}
								} else if (role.equalsIgnoreCase("sales")) {
									System.out.println("show marketing jobs:");
								} else if (role.equalsIgnoreCase("HR")) {
									System.out.println("show hr jobs");
								} else {
									System.out.println("this role is not available!");
								}

								System.out.println("Enable notifications? (true/false)");
								boolean onNotification = sc.nextBoolean();
								if (onNotification) {
									System.out.println("notification enabled");
									System.out.println("Enter alert type: daily / weekly / none");
									String alertType = sc.next();
									if (alertType.equalsIgnoreCase("daily")) {
										System.out.println("send daily alerts");
									} else if (alertType.equalsIgnoreCase("weekly")) {
										System.out.println("Send weekly digest");
									} else {                                            
										System.out.println("no alerts selected");
									}
								} else {
									System.out.println("notification-Off");
								}
							} else {
								System.out.println("upload resume first!");
							}

						} else if (expectedsalary - offeredsal <= offeredsal * (10.0 / 100)) {
							System.out.println("negotiable");
						} else {
							System.out.println("Rejected!");
						}

					} else if (exp >= 2) {
						System.out.println("just Okay eligible!");
					} else {
						System.out.println("underqualified!");
					}
				} else {
					System.out.println("Skills does not matched!");
				}

			} else if (profileCompletion >= 60) {
				System.out.println("Average profile please update your skills!");
			} else {
				System.out.println("Weak complete your profile!");
			}
		} else if (username.equals("Pavan") && (!password.equals("Pavan@123"))) {
			System.out.println("Incorrect Password!");
		} else {
			System.out.println("Please register!! User not found");
		}

	}

}
