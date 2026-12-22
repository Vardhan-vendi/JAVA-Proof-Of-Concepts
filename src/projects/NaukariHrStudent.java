
package projects;

import java.util.Scanner;

public class NaukariHrStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.err.print("""
                Hello! Welcome to KATTAPPA HI-TECH solutions.

                Are you interested in applying for the Junior Java Developer position?
                """);

        boolean hasInterest = sc.nextBoolean();

        if (hasInterest) {

            System.out.println("Continue the interview");

            System.out.print("Are you a 'Graduate'(type 'graduate') or 'Final Year Student'(type 'student') : ");

            sc.nextLine();
            String standard = sc.nextLine().trim();

            if ("Graduate".equalsIgnoreCase(standard) || "Student".equalsIgnoreCase(standard)) {

                System.err.print("Highest qualification : B.Tech / B.E / B.Sc / BCA / MCA / M.Tech : ");

                String qualification = sc.nextLine().trim();

                if (qualification.equalsIgnoreCase("MCA")
                        || qualification.equalsIgnoreCase("B.Sc")
                        || qualification.equalsIgnoreCase("B.Tech")
                        || qualification.equalsIgnoreCase("M.Tech")
                        || qualification.equalsIgnoreCase("B.E")
                        || qualification.equalsIgnoreCase("BCA")) {

                    String message = "Graduate".equalsIgnoreCase(standard)
                            ? "Year of passout: "
                            : "Expected year of passing: ";

                    System.out.print(message);

                    int passingYear = sc.nextInt();

                    if (passingYear >= 2020 && passingYear <= 2027) {

                        System.out.print("What is your graduation percentage? ");

                        float percent = sc.nextFloat();

                        if (percent >= 65 && percent <= 100) {

                            System.out.print("Do you have any active backlogs? ");

                            boolean hasBacklogs = sc.nextBoolean();

                            boolean eligibleBacklogs = true;

                            if (hasBacklogs) {

                                System.out.print("How many active backlogs do you have? ");

                                int backlogsCount = sc.nextInt();

                                if (backlogsCount >= 0 && backlogsCount <= 2) {

                                    System.out.println("You are eligible to proceed with the recruitment process.");

                                } else {

                                    System.err.println("Candidates must have zero or at most two active backlogs to proceed with this recruitment.");

                                    eligibleBacklogs = false;
                                }

                            }

                            if (eligibleBacklogs) {

                                System.out.print("Do you have knowledge of Core Java? ");

                                boolean hasJavaSkill = sc.nextBoolean();

                                if (hasJavaSkill) {

                                    System.out.print("Do you have knowledge of SQL? ");

                                    boolean hasSqlSkill = sc.nextBoolean();

                                    if (hasSqlSkill) {

                                        System.out.print("Do you have knowledge of Spring Boot? ");

                                        boolean hasSpringBootSkill = sc.nextBoolean();

                                        System.out.print("Would you be interested in being considered for a Java Trainee position instead? ");

                                        boolean javaTrineeInterested = sc.nextBoolean();

                                        boolean juniorDeveloper = hasSpringBootSkill
                                                && (!javaTrineeInterested
                                                || "Graduate".equalsIgnoreCase(standard));

                                        boolean javaTrainee = !juniorDeveloper;

                                        if (juniorDeveloper) {

                                            System.out.println("You are shortlisted for Junior Java Developer consideration.");

                                        } else if (javaTrainee) {

                                            System.out.println("You are considered for the Java Trainee position.");

                                        }

                                        // Experience Assessment

                                        System.err.print("Do you have any previous work experience? ");

                                        boolean hasExperience = sc.nextBoolean();

                                        if (hasExperience) {

                                            System.out.print("How many years of experience do you have? ");

                                            float experience = sc.nextFloat();

                                            System.out.println("Your experience of " + experience + " years will be considered during screening.");

                                        } else {

                                            System.out.println("No problem! Freshers are also eligible for this position.");

                                        }

                                        // Project Assessment

                                        System.out.print("Have you developed any Java-based projects? ");

                                        boolean hasProjects = sc.nextBoolean();

                                        if (hasProjects) {

                                            sc.nextLine();

                                            System.out.print("Please provide your Java project name: ");

                                            String projectName = sc.nextLine();

                                            System.out.println("Great! Your project " + projectName + " will be evaluated during technical screening.");

                                        } else {

                                            System.out.println("Practical project experience is preferred. You may still proceed, but project experience will be evaluated during technical screening.");

                                        }

                                        // Internship Assessment

                                        System.err.print("Have you completed any internship related to Java or software development? ");

                                        boolean hasInternship = sc.nextBoolean();

                                        if (hasInternship) {

                                            sc.nextLine();

                                            System.out.print("Please mention your internship organization: ");

                                            String internshipCompany = sc.nextLine();

                                            System.out.println("Great! Your internship at " + internshipCompany + " will be considered.");

                                        } else {

                                            System.out.println("That's okay. Internship experience is not mandatory for this position.");

                                        }

                                        // Location Verification

                                        System.out.print("Are you willing to work from our Hyderabad office? ");

                                        boolean willingToRelocate = sc.nextBoolean();

                                        if (willingToRelocate) {

                                            // Technical Assessment

                                            System.out.print("Are you comfortable attending a technical interview and completing a coding assessment? ");

                                            boolean attendTechnical = sc.nextBoolean();

                                            if (attendTechnical) {

                                                System.out.println("""
                                                        ----------------------------------------
                                                        CONGRATULATIONS!
                                                        ----------------------------------------

                                                        Your initial HR screening is completed.

                                                        Position: """ + (juniorDeveloper
                                                        ? "Junior Java Developer"
                                                        : "Java Trainee") + """

                                                        Application Status: Shortlisted for Technical Assessment.

                                                        You will receive the assessment link through your registered email.

                                                        Thank you for applying to KATTAPPA HI-TECH solutions!
                                                        ----------------------------------------
                                                        """);

                                            } else {

                                                System.err.println("The technical interview and coding assessment are mandatory stages of our recruitment process.");

                                                System.out.println("Thank you for your time. You may apply again when you are ready for the assessment.");

                                            }

                                        } else {

                                            System.err.println("Unfortunately, this position currently requires working from our Hyderabad office.");

                                            System.out.println("Thank you for your interest. We will keep your profile for future opportunities.");

                                        }

                                    } else {

                                        System.err.println("SQL knowledge is required for this position. You may apply again after developing these skills.");

                                    }

                                } else {

                                    System.err.println("Core Java knowledge is mandatory for this position. We recommend strengthening your Java fundamentals.");

                                }

                            }

                        } else {

                            System.err.println("Unfortunately, you do not meet our minimum academic eligibility criteria.");

                        }

                    } else {

                        System.err.println("Your passing year does not match our current eligibility criteria.");

                    }

                } else {

                    System.err.println("Your qualification does not match our current eligibility criteria.");

                }

            } else {

                System.err.println("Sorry, this opportunity is currently available only for graduates and final-year students.");

            }

        } else {

            System.out.println("Thank you for your interest. We hope to connect with you in the future.");

        }

        sc.close();

    }

}
