package me.shingas.pvpZones.data;

import java.util.List;

public class PVPSettings {

    private boolean blockCommands = true;
    private String blockedCommandMessage = "<red>You cannot run this command inside PVP Zones!";

    private List<String> blockedCommands = List.of(

    );

    private int particlesPerBlock = 2;
    private int particleHeight = 15;
    private int particleViewDistance = 1024;

    private String enterTitle = "<red>You have entered the <zone>";
    private String enterSubtitle = "<gray>You are no longer safe.";

    private String leaveTitle = "<green>You have left the <zone>";
    private String leaveSubtitle = "<gray>You are safe.";

    private List<String> enterCommands = List.of(
            "pvp on <player>",
            "hiddenarmor show <player>"
    );
    private List<String> leaveCommands = List.of(
            "pvp off <player>"
    );

    public PVPSettings() {
    }

    public boolean isBlockCommands() {
        return blockCommands;
    }

    public void setBlockCommands(boolean blockCommands) {
        this.blockCommands = blockCommands;
    }

    public String getBlockedCommandMessage() {
        return blockedCommandMessage;
    }

    public void setBlockedCommandMessage(String blockedCommandMessage) {
        this.blockedCommandMessage = blockedCommandMessage;
    }

    public List<String> getBlockedCommands() {
        return blockedCommands;
    }

    public void setBlockedCommands(List<String> blockedCommands) {
        this.blockedCommands = blockedCommands;
    }

    public int getParticlesPerBlock() {
        return particlesPerBlock;
    }

    public void setParticlesPerBlock(int particlesPerBlock) {
        this.particlesPerBlock = particlesPerBlock;
    }

    public int getParticleHeight() {
        return particleHeight;
    }

    public void setParticleHeight(int particleHeight) {
        this.particleHeight = particleHeight;
    }

    public int getParticleViewDistance() {
        return particleViewDistance;
    }

    public String getEnterTitle() {
        return enterTitle;
    }

    public void setEnterTitle(String enterTitle) {
        this.enterTitle = enterTitle;
    }

    public String getEnterSubtitle() {
        return enterSubtitle;
    }

    public void setEnterSubtitle(String enterSubtitle) {
        this.enterSubtitle = enterSubtitle;
    }

    public String getLeaveTitle() {
        return leaveTitle;
    }

    public void setLeaveTitle(String leaveTitle) {
        this.leaveTitle = leaveTitle;
    }

    public String getLeaveSubtitle() {
        return leaveSubtitle;
    }

    public void setLeaveSubtitle(String leaveSubtitle) {
        this.leaveSubtitle = leaveSubtitle;
    }

    public List<String> getEnterCommands() {
        return enterCommands;
    }

    public void setEnterCommands(List<String> enterCommands) {
        this.enterCommands = enterCommands;
    }

    public List<String> getLeaveCommands() {
        return leaveCommands;
    }

    public void setLeaveCommands(List<String> leaveCommands) {
        this.leaveCommands = leaveCommands;
    }
}