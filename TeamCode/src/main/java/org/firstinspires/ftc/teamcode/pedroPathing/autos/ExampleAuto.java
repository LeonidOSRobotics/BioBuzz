//Continue With Autonomous usage In Pedro Pathing 3


package org.firstinspires.ftc.teamcode.pedroPathing.autos;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;

import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "Example Auto")
public class ExampleAuto extends OpMode {
private Follower follower;
private final PoseFactory p = PoseFactory.degrees();

//the poses
    private final Pose startPose = p.of(24,24,0);//random numbers
    private final Pose controlPose = p.of(36, 60, 45); //For curve
    private final Pose park = p.of(48,48,90);


    private Path park() {
        return line(startPose, park).linear(startPose, park);

            //return curve(startPose, controlPose, park).linear(startPose, park); For Curve


    }
    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
    }

    @Override
    public void start() {
        schedule(follow(follower, park()));
    }

    @Override
    public void loop() {
        follower.update();
       Scheduler.execute();
    }
}