package org.firstinspires.ftc.teamcode.commands.pidfgraphingsubsystem;

import com.seattlesolvers.solverslib.command.CommandBase;

public class GraphPIDFCommand extends CommandBase {
    private final Telemetry pidfGraphingSubsystem;

    public GraphPIDFCommand(Telemetry pidfGraphingSubsystem) {
        this.pidfGraphingSubsystem = pidfGraphingSubsystem;
    }

    @Override
    public void execute() {
        pidfGraphingSubsystem.update();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
