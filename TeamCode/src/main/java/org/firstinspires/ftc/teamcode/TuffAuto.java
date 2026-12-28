//package org.firstinspires.ftc.teamcode;
//
//import static com.pedropathing.api.Paths.*;
//import static com.pedropathing.ivy.Scheduler.schedule;
//import static com.pedropathing.ivy.commands.Commands.waitMs;
//import static com.pedropathing.ivy.commands.Commands.waitUntil;
//import static com.pedropathing.ivy.groups.Groups.deadline;
//import static com.pedropathing.ivy.groups.Groups.parallel;
//import static com.pedropathing.ivy.groups.Groups.race;
//import static com.pedropathing.ivy.groups.Groups.sequential;
//import static com.pedropathing.ivy.pedro.PedroCommands.follow;
//
//import com.pedropathing.api.Paths;
//
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.ivy.Command;
//import com.pedropathing.ivy.Scheduler;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.teamcode.AutoAimNoOffsets;
//import org.firstinspires.ftc.teamcode.Team4602HM2027;
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//
//@Autonomous
//public class TuffAuto extends OpMode {
//    Team4602HM2027 robot = new Team4602HM2027();
//    private Follower follower; // Add this
//
//    private final PoseFactory poseFactory = PoseFactory.degrees();
//
//    private final Pose start = poseFactory.of(58, 8.75, -90);
//    private final Pose garden1 = poseFactory.of(10, 8.75, -90);
//    private final Pose garden1Control1 = poseFactory.of(33.7887, 62.6567, 0);
//    private final Pose backFromGarden = poseFactory.of(10, 18.75, -90);
//    private final Pose garden2 = poseFactory.of(10, 8.75, -90);
//    private final Pose shootPos1Start = poseFactory.of(10, 8.75, -90);
//    private final Pose shootPos1 = poseFactory.of(47, 116, 90);
//    private final Pose shootPos1Control1 = poseFactory.of(44.23, 15.56, 0);
//    private final Pose shootPos1Control2 = poseFactory.of(12.34, 120.13, 0);
//    private final Pose flowerIntake1 = poseFactory.of(47, 121.75, 90);
//    private final Pose flowerIntake2Start = poseFactory.of(47, 121.75, 90);
//    private final Pose flowerIntake2 = poseFactory.of(19.75, 47, 180);
//    private final Pose flowerIntake2Control1 = poseFactory.of(20.5218, 119.849, 0);
//    private final Pose flowerIntake2Control2 = poseFactory.of(43.3982, 38.7181, 0);
//    private final Pose shootPos2Start = poseFactory.of(19.75, 47, 180);
//    private final Pose shootPos2 = poseFactory.of(47, 116, 90);
//    private final Pose shootPos2Control1 = poseFactory.of(30.9531, 126.7838, 0);
//    private final Pose park = poseFactory.of(10.5533, 116, 90);
//
//    double turretD = 0.0017;
//
//    double turretP = 0.034;
//
//    int turretTargetPosition = 0;
//
//    double turretLastError = 0;
//
//    double turretError = 0;
//
//    int turretTolerance = 2;
//
//    double shooterkS = 0.0865;
//
//    double shooterkV = 0.000314;
//    double shooterP = 0.00218;
//
//    int regressionVelocity = 1030;
//
//    ElapsedTime Turrettimer = new ElapsedTime();
//
//    ElapsedTime IntakeTimer = new ElapsedTime();
//
//    ElapsedTime ShooterTimer = new ElapsedTime();
//
//    ElapsedTime turretLoopTimer = new ElapsedTime();
//    public Command turret() {
//        AutoAimNoOffsets autoAim = new AutoAimNoOffsets(robot);
//
//        return Command.build()
//                .setStart(() -> {
//                    Turrettimer.reset();
//                    turretLoopTimer.reset();
//                })
//                .setExecute(() -> {
//                    turretTargetPosition = autoAim.TurretAim(follower.pose().x(),follower.pose().y(), Math.toDegrees(follower.pose().heading()),true);
//                    turretError = turretTargetPosition - robot.Turret.getCurrentPosition();
//                    setTurretPower(turretError,turretLastError);
//                    turretLastError = turretError;
//                })
//                .setDone(() -> Turrettimer.milliseconds() >= 35000)
//                .setEnd(endCondition -> {
//
//                })
//                .requiring();
//    }
//
//    public Command intake() {
//        return Command.build()
//                .setStart(() -> {
//                    IntakeTimer.reset();
//                })
//                .setExecute(() -> {
//                    robot.transfer.setPower(0.98);
//                })
//                .setEnd(endCondition -> {
//                    robot.transfer.setPower(0);
//                });
//    }
//
//    public Command rampUpShooter() {
//        return Command.build()
//                .setStart(() -> {
//                    robot.gate.setPosition(0);
//                })
//                .setExecute(() -> {
//                    setShooterPower(regressionVelocity);
//                })
//                .setEnd(endCondition -> {
//                    robot.leftShooter.setPower(0);
//                    robot.rightShooter.setPower(0);
//                });
//    }
//
//    public Command Shoot() {
//        return Command.build()
//                .setStart(() -> {
//                })
//                .setExecute(() -> {
//                    robot.gate.setPosition(0.2);
//                })
//                .setEnd(endCondition -> {
//                    robot.gate.setPosition(0);
//                });
//    }
//
//    public Command waitUntilShooter() {
//        return waitUntil(() -> Math.abs(robot.leftShooter.getVelocity() - regressionVelocity) < 40);
//    }
//    public Path garden1() {
//        return Paths.curve(start, garden1Control1, garden1).constant(garden1);
//    }
//
//    public Path backFromGarden() {
//        return Paths.line(garden1, backFromGarden).constant(backFromGarden);
//    }
//
//    public Path garden2() {
//        return Paths.line(backFromGarden, garden2).constant(garden2);
//    }
//
//    public Path shootPos1() {
//        return Paths.curve(shootPos1Start, shootPos1Control1, shootPos1Control2, shootPos1).linear(shootPos1Start, shootPos1);
//    }
//
//    public Path flowerIntake1() {
//        return Paths.line(shootPos1, flowerIntake1).constant(flowerIntake1);
//    }
//
//    public Path flowerIntake2() {
//        return Paths.curve(flowerIntake2Start, flowerIntake2Control1, flowerIntake2Control2, flowerIntake2).linear(flowerIntake2Start, flowerIntake2);
//    }
//
//    public Path shootPos2() {
//        return Paths.curve(shootPos2Start, shootPos2Control1, shootPos2).linear(shootPos2Start, shootPos2);
//    }
//
//    public Path park() {
//        return Paths.line(shootPos2, park).constant(park);
//    }
//
//    private Command autoRoutine() {
//        return parallel(turret(),
//                sequential(
//                        race(waitUntilShooter(),rampUpShooter(),waitMs(3000)),
//                        race(rampUpShooter(),intake(),Shoot(),waitMs(1000)),
//                        follow(follower, garden1()),
//                        race(intake(),
//                                sequential(
//                                        waitMs(1000),
//                                        follow(follower, backFromGarden()),
//                                        waitMs(400),
//                                        race(waitMs(2000),follow(follower, garden2())),
//                                        waitMs(500)
//                                )),
//                        race(rampUpShooter(),
//                                sequential(follow(follower, shootPos1()),
//                                        race(intake(),
//                                            sequential(
//                                                race(waitUntilShooter(), waitMs(1000)),
//                                                race(waitMs(1000),Shoot()),
//                                                follow(follower, flowerIntake1()),
//                                                waitMs(2000),
//                                                race(waitMs(1000),Shoot())
//                                                    )
//                                                ),
//                                        sequential(follow(follower, flowerIntake2()),
//                                                race(intake(),
//                                                sequential(
//                                                waitMs(2000),
//                                                sequential(follow(follower, shootPos2()),
//                                                        race(waitMs(1000),Shoot()))))))),
//                        follow(follower, park())
//                )
//        );
//
//
//
//
//
//    }
//
//    @Override
//    public void init() {
//        Scheduler.reset();
//        robot.Map(hardwareMap);
//
//        // Zero the turret encoder at its physical starting position
//        robot.Turret.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
//        robot.Turret.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
//
//        follower = Constants.create(hardwareMap);
//        follower.setPose(start);
//        robot.gate.setPosition(0.2);
//        follower.update();
//    }
//
//    @Override
//    public void init_loop() {
//        // Keeps Pinpoint/IMU locked to the exact start pose until you press Play
//        follower.setPose(start);
//        follower.update();
//    }
//
//    @Override
//    public void start() {
//        schedule(autoRoutine());
//    }
//
//    @Override
//    public void loop() {
//        follower.update();
//        Scheduler.execute();
//        telemetry.addData("Target Position", "%d", turretTargetPosition);
//        telemetry.addData("Current Position", "%d", robot.Turret.getCurrentPosition());
//        telemetry.addData("Pos", "(" + follower.pose().x() + "," + follower.pose().y() + ")");
//        telemetry.addData("Heading", "%.1f", follower.pose().heading());
//
//    }
//
//    @Override
//    public void stop() {
//        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
//    }
//
//    public void setShooterPower(double goalVelocity){
//        double shooterError = goalVelocity - robot.leftShooter.getVelocity();
//        robot.leftShooter.setPower((shooterkV * goalVelocity) + (shooterP * shooterError) + shooterkS);
//        robot.rightShooter.setPower((shooterkV * goalVelocity) + (shooterP * shooterError) + shooterkS);
//
//    }
//    public void setTurretPower(double error, double lastError){
//        double dt = Math.max(Turrettimer.seconds(), 1e-4);
//        turretLoopTimer.reset();
//        if(Math.abs(error) > turretTolerance){
//            robot.Turret.setPower((turretP * error) + (turretD * ((error-lastError)/dt)));
//        }else{
//            robot.Turret.setPower(0);
//        }
//    }
//}
