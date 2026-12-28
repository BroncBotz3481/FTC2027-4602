//package org.firstinspires.ftc.teamcode;
//
//import static com.pedropathing.ivy.Scheduler.schedule;
//import static com.pedropathing.ivy.commands.Commands.waitMs;
//import static com.pedropathing.ivy.groups.Groups.parallel;
//import static com.pedropathing.ivy.groups.Groups.sequential;
//import static com.pedropathing.ivy.pedro.PedroCommands.follow;
//
//import com.pedropathing.api.Paths;
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.ivy.Command;
//import com.pedropathing.ivy.Scheduler;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//@Autonomous
//public class ShootIntakeShootParkAuto extends OpMode {
//    Team4602HM2027 robot = new Team4602HM2027();
//    private Follower follower; // Add this
//    private final PoseFactory poseFactory = PoseFactory.degrees();
//
//
//
//
//    private final Pose start = poseFactory.of(57.6158, 7.052, -90);
//    private final Pose shoot1 = poseFactory.of(32.4296, 18.0469, -90);
//    private final Pose intake1 = poseFactory.of(13.8227, 8.5045, -90);
//    private final Pose intake1_control = poseFactory.of(28.5761, 31.4868, 0);
//    private final Pose intake2 = poseFactory.of(8.4882, 8.9353, -90);
//    private final Pose intake2_control = poseFactory.of(9.6687, 28.7457, 0);
//    private final Pose shoot2 = poseFactory.of(40.7501, 120.5253, -180);
//    private final Pose shoot2_control = poseFactory.of(21.6027, 69.3725, 0);
//    private final Pose park = poseFactory.of(7.6414, 107.4502, -174.6937);
//
//    public Path path1() {
//        return Paths.line(start, shoot1).linear(start, shoot1);
//    }
//
//    public Path path2() {
//        return Paths.curve(shoot1, intake1_control, intake1).linear(shoot1, intake1);
//    }
//
//    public Path path3() {
//        return Paths.curve(intake1, intake2_control, intake2).linear(intake1, intake2);
//    }
//
//    public Path path4() {
//        return Paths.curve(intake2, shoot2_control, shoot2).linear(intake2, shoot2);
//    }
//
//    public Path path5() {
//        return Paths.line(shoot2, park).tangent();
//    }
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
//    ElapsedTime timer = new ElapsedTime();
//    AutoAimNoOffsets autoAim = new AutoAimNoOffsets(robot);
//
//    public Command shoot() {
//        AutoAimNoOffsets autoAim = new AutoAimNoOffsets(robot);
//
//        return Command.build()
//                .setStart(() -> {
//                    timer.reset();
//                    robot.gate.setPosition(0.2);
//                })
//                .setExecute(() -> {
//                    setShooterPower(regressionVelocity);
//
//                    if (timer.milliseconds() >= 4000) {
//                        robot.gate.setPosition(0);
//                    }
//
//                    // After 5 seconds (4s + 1s), run the transfer
//                    if (timer.milliseconds() >= 5000) {
//                        robot.IntakeTransfer.setPower(0.98);
//                    }
//
//                })
//                .setDone(() -> timer.milliseconds() >= 8000)
//                .setEnd(endCondition -> {
//                    robot.IntakeTransfer.setPower(0);
//                    robot.leftShooter.setPower(0);
//                    robot.rightShooter.setPower(0);
//                    robot.gate.setPosition(0);
//                })
//                .requiring(robot.leftShooter,
//                        robot.rightShooter,
//                        robot.IntakeTransfer,
//                        robot.gate);
//    }
//    public Command turret() {
//        AutoAimNoOffsets autoAim = new AutoAimNoOffsets(robot);
//
//        return Command.build()
//                .setStart(() -> {
//
//                })
//                .setExecute(() -> {
//                    turretTargetPosition = autoAim.TurretAim(follower.pose().x(),follower.pose().y(), Math.toDegrees(follower.pose().heading()),true);
//                    turretError = turretTargetPosition - robot.Turret.getCurrentPosition();
//                    setTurretPower(turretError,turretLastError);
//                    turretLastError = turretError;
//                })
//                .setDone(() -> timer.milliseconds() >= 10000)
//                .setEnd(endCondition -> {
//
//                })
//                .requiring();
//    }
//    public Command intake() {
//        return Command.build()
//                .setStart(() -> {
//                    timer.reset();
//                    robot.gate.setPosition(0);
//                })
//                .setExecute(() -> {
//                    robot.IntakeTransfer.setPower(0.98);
//                })
//                .setDone(() -> timer.milliseconds() >= 3500)
//                .setEnd(endCondition -> {
//                    robot.IntakeTransfer.setPower(0);
//                });
//    }
//    public Path shootPosition1() {
//        return Paths.line(start, shoot1).constant(shoot1);
//    }
//    public Path shootPosition2() {
//        return Paths.line(intake2, shoot2).constant(shoot2);
//    }
//    public Path intakePosition1() {
//        return Paths.line(shoot1,intake1).constant(intake1);
//    }
//    public Path intakePosition2() {
//        return Paths.line(intake1,intake2).constant(intake2);
//    }
//    public Path park() {
//        return Paths.line(shoot2, park).tangent();
//    }
//    private Command autoRoutine() {
//        return parallel(turret(),
//                sequential(
//                follow(follower, shootPosition1()),
//                shoot(),
//                follow(follower, intakePosition1()),
//                intake(),
//                follow(follower, intakePosition2()),
//                intake(),
//                follow(follower, shootPosition2()),
//                shoot(),
//                follow(follower, park())
//                )
//        );
//    }
//
//    @Override
//    public void init() {
//        Scheduler.reset();
//        robot.Map(hardwareMap);
//        follower = Constants.create(hardwareMap);
//        follower.setPose(start);
//        robot.gate.setPosition(0.2);
//        follower.update();
//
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
//    }
//
//    @Override
//    public void stop() {
//        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
//    }
//    public void setTurretPower(double error, double lastError){
//        if(Math.abs(error) > turretTolerance){
//            double dt = Math.max(timer.seconds(), 1e-4);
//            robot.Turret.setPower((turretP * error) + (turretD * ((error-lastError)/dt)));
//        }else{
//            robot.Turret.setPower(0);
//        }
//    }
//    public void setShooterPower(double goalVelocity){
//        double shooterError = goalVelocity - robot.leftShooter.getVelocity();
//        robot.leftShooter.setPower((shooterkV * goalVelocity) + (shooterP * shooterError) + shooterkS);
//        robot.rightShooter.setPower((shooterkV * goalVelocity) + (shooterP * shooterError) + shooterkS);
//    }
//}
