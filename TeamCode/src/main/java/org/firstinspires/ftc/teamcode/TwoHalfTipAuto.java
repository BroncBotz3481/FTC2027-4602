package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.qualcomm.robotcore.util.Range.clip;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class TwoHalfTipAuto extends OpMode {
    Team4602HM2027 robot = new Team4602HM2027();
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.9874, 8.3079, 180);
    private final Pose garden = poseFactory.of(8.0961, 8.2002, -90);
    private final Pose gardenControl1 = poseFactory.of(33.2121, 23.6138, 0);
    private final Pose shoottwoStart = poseFactory.of(8.0961, 8.2002, -90);
    private final Pose shoottwo = poseFactory.of(46.6561, 130.4984, 90);
    private final Pose shoottwoControl1 = poseFactory.of(21.4972, 29.3985, 0);
    private final Pose shoottwoControl2 = poseFactory.of(26.9379, 103.4198, 0);
    private final Pose intoflowerStart = poseFactory.of(46.6561, 130.4984, 90);
    private final Pose intoflower = poseFactory.of(46.869, 133.5785, 90);
    private final Pose outflowerStart = poseFactory.of(46.869, 133.5785, 90);
    private final Pose outflower = poseFactory.of(46.958, 125.2212, 90);
    private final Pose flowerintaketwoStart = poseFactory.of(46.958, 125.2212, 90);
    private final Pose flowerintaketwo = poseFactory.of(11.3551, 46.4665, 180);
    private final Pose flowerintaketwoControl1 = poseFactory.of(25.6583, 99.7432, 0);
    private final Pose flowerintaketwoControl2 = poseFactory.of(30.5024, 54.1496, 0);
    private final Pose shootfourStart = poseFactory.of(11.3551, 46.4665, 180);
    private final Pose shootfour = poseFactory.of(36.4153, 22.8144, 180);
    private final Pose shootfourControl1 = poseFactory.of(30.8825, 49.361, 0);
    private final Pose parkStart = poseFactory.of(36.4153, 22.8144, 180);
    private final Pose park = poseFactory.of(9.9811, 99.4713, 180);

    public Path garden() {
        return Paths.curve(start, gardenControl1, garden).linear(start, garden);
    }

    public Path shoottwo() {
        return Paths.curve(shoottwoStart, shoottwoControl1, shoottwoControl2, shoottwo).linear(shoottwoStart, shoottwo);
    }

    public Path intoflower() {
        return Paths.line(intoflowerStart, intoflower).linear(intoflowerStart, intoflower);
    }

    public Path outflower() {
        return Paths.line(outflowerStart, outflower).linear(outflowerStart, outflower);
    }

    public Path flowerintaketwo() {
        return Paths.curve(flowerintaketwoStart, flowerintaketwoControl1, flowerintaketwoControl2, flowerintaketwo).linear(flowerintaketwoStart, flowerintaketwo);
    }

    public Path shootfour() {
        return Paths.curve(shootfourStart, shootfourControl1, shootfour).linear(shootfourStart, shootfour);
    }

    public Path park() {
        return Paths.line(parkStart, park).linear(parkStart, park);
    }

    double turretD = 0.0017;

    double turretP = 0.034;

    int turretTargetPosition = 0;

    double turretLastError = 0;

    double turretError = 0;

    int turretTolerance = 2;


    double shooterkS = 0.090010;

    double shooterkV = 0.000331;
    double shooterP = 0.000970;

    int regressionVelocity = 1040;


    double flowerShoot = 0.75;
    double flowerIntake = 0;


    ElapsedTime Turrettimer = new ElapsedTime();

    ElapsedTime IntakeTimer = new ElapsedTime();

    ElapsedTime ShooterTimer = new ElapsedTime();

    ElapsedTime turretLoopTimer = new ElapsedTime();
    public Command turret() {
        AutoAimNoOffsets autoAim = new AutoAimNoOffsets(robot);

        return Command.build()
                .setStart(() -> {
                    Turrettimer.reset();
                    turretLoopTimer.reset();
                })
                .setExecute(() -> {
                    turretTargetPosition = autoAim.TurretAim(follower.pose().x(),follower.pose().y(), Math.toDegrees(follower.pose().heading()),true);
                    turretError = turretTargetPosition - robot.intake.getCurrentPosition();
                    setTurretPower(turretError,turretLastError);
                    turretLastError = turretError;
                })
                .setDone(() -> Turrettimer.milliseconds() >= 35000)
                .setEnd(endCondition -> {

                })
                .requiring();
    }

    public Command intake() {
        return Command.build()
                .setStart(() -> {
                    IntakeTimer.reset();
                })
                .setExecute(() -> {
                    robot.intake.setPower(0.98);
                    robot.transfer.setPower(-0.98);
                    robot.kicker.setPower(0.98);
                })
                .setEnd(endCondition -> {
                    robot.intake.setPower(0);
                    robot.transfer.setPower(0);
                    robot.kicker.setPower(0);
                });
    }
    public Command rampIntake() {
        return Command.build()
                .setStart(() -> {
                })
                .setExecute(() -> {
                    robot.flowerrampright.setPosition(flowerIntake);
                })
                .setEnd(endCondition -> {

                });
    }
    public Command rampUp(){
        return Command.build()
                .setStart(() -> {
                })
                .setExecute(() -> {
                    robot.flowerrampright.setPosition(flowerShoot);
                })
                .setEnd(endCondition -> {

                });
    }
    public Command waitUntilShooter() {
        return waitUntil(() -> Math.abs(robot.shooter.getVelocity() - regressionVelocity) < 40);
    }
    public Command rampUpShooter() {
        return Command.build()
                .setStart(() -> {

                })
                .setExecute(() -> {
                    setShooterPower(regressionVelocity);
                })

                .setEnd(endCondition -> {
                    robot.shooter.setPower(0);
                });
    }

    public Command Shoot() {
        return Command.build()
                .setStart(() -> {
                    ShooterTimer.reset();
                })
                .setExecute(() -> {
                    robot.kicker.setPower(-0.98);
                    robot.transfer.setPower(0.98);
                })
                .setDone(() -> ShooterTimer.milliseconds() >= 1500)
                .setEnd(endCondition -> {
                    robot.kicker.setPower(0);
                    robot.transfer.setPower(0);
                });
    }

    private Command autoRoutine() {
        return parallel(
                turret(),
                sequential(
                        sequential(
                                parallel(
                                        rampUpShooter(),
                                        waitMs(1500)
                                )
                        ),
                        Shoot(),
                        parallel(
                                follow(follower, garden()),
                                intake(),
                                waitMs(3600)
                        ),
                        parallel(
                                follow(follower, shoottwo()),
                                rampUpShooter()
                        ),
                        Shoot(),
                        rampIntake(),
                        parallel(
                                follow(follower, intoflower()),
                                intake(),
                                waitMs(1500)
                        ),
                        rampUp(),
                        parallel(
                                follow(follower, outflower()),
                                intake(),
                                rampUpShooter()
                        ),
                        Shoot(),
                        rampIntake(),
                        parallel(
                                follow(follower, flowerintaketwo()),
                                intake()
                        ),
                        parallel(
                                follow(follower, shootfour()),
                                rampUpShooter()
                        ),
                        rampUp(),
                        Shoot(),
                        follow(follower, park())
                )
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot.Map(hardwareMap);

        // Zero the turret encoder at its physical starting position
        robot.intake.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        robot.intake.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void init_loop() {
        // Keeps Pinpoint/IMU locked to the exact start pose until you press Play
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void start() {
        setShooterPower(regressionVelocity);
        robot.flowerrampright.setPosition(flowerShoot);
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        telemetry.addData("Target Position", "%d", turretTargetPosition);
        telemetry.addData("Current Position", "%d", robot.intake.getCurrentPosition());
        telemetry.addData("Pos", "(" + follower.pose().x() + "," + follower.pose().y() + ")");
        telemetry.addData("Heading", "%.1f", follower.pose().heading());

    }

    @Override
    public void stop() {
        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
        setShooterPower(0);
    }

    public void setShooterPower(double goalVelocity){
        double shooterError = goalVelocity - robot.shooter.getVelocity();
        robot.shooter.setPower((shooterkV * goalVelocity) + (shooterP * shooterError) + shooterkS);

    }
    public void setTurretPower(double error, double lastError){
        double dt = Math.max(Turrettimer.seconds(), 1e-4);
        double turretPower = (turretP * error) + (turretD * ((error-lastError)/dt));
        turretPower = clip(turretPower, -1.0, 1.0);
        robot.leftturret.setPower(turretPower);
    }
}
