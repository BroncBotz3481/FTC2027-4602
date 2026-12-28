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
//public class ChudAuto extends OpMode {
//    Team4602HM2027 robot = new Team4602HM2027();
//    private Follower follower; // Add this
//
//    private final PoseFactory poseFactory = PoseFactory.degrees();
//
//    private final Pose start = poseFactory.of(59, 133.5, 90);
//    private final Pose path1 = poseFactory.of(30.75, 114.5, 90);
//    private final Pose path1Control1 = poseFactory.of(66.0639, 113.1524, 0);
//    private final Pose point2 = poseFactory.of(15, 114.5, 90);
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
//    int turretTolerance = 5;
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
//                    turretError = turretTargetPosition - robot.intake.getCurrentPosition();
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
//    public Path ShootPos() {
//        return Paths.curve(start, path1Control1, path1).constant(path1);
//    }
//
//    public Path Park() {
//        return Paths.line(path1, point2).constant(point2);
//    }
//
//    private Command autoRoutine() {
//
//        return parallel(
//                turret(),
//                sequential(
//                        waitMs(7000),
//                        race(rampUpShooter(),
//                                sequential(
//                                        follow(follower, ShootPos()),
//                                        waitMs(1000),
//                                        race(intake(), Shoot(), waitMs(2000))
//                                )
//                            ),
//                        follow(follower, Park())
//                    )
//            );
//    }
//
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
