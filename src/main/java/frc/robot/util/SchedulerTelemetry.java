// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.util;

import org.wpilib.command3.Scheduler;
import org.wpilib.command3.SchedulerEvent;
import org.wpilib.datalog.DataLog;
import org.wpilib.datalog.ProtobufLogEntry;
import org.wpilib.datalog.StringLogEntry;

/** Records command scheduler events and state to a data log. */
public class SchedulerTelemetry {
  /** Data log entry that holds one string per command lifecycle event. */
  public static final String kEventsEntry = "Scheduler/Events";

  /** Data log entry that holds a snapshot of the scheduler for each loop. */
  public static final String kStateEntry = "Scheduler/State";

  private final Scheduler m_scheduler;
  private final StringLogEntry m_eventLog;
  private final ProtobufLogEntry<Scheduler> m_stateLog;

  /**
   * Starts recording scheduler events. Create only one instance per scheduler, because scheduler
   * listeners cannot be removed.
   *
   * @param scheduler the scheduler to observe
   * @param log the data log to write to
   */
  public SchedulerTelemetry(Scheduler scheduler, DataLog log) {
    m_scheduler = scheduler;
    m_eventLog = new StringLogEntry(log, kEventsEntry);
    m_stateLog = ProtobufLogEntry.create(log, kStateEntry, Scheduler.proto);
    scheduler.addEventListener(this::logEvent);
  }

  /** Records the current scheduler state. Call once per loop, after the scheduler runs. */
  public void update() {
    m_stateLog.append(m_scheduler);
  }

  private void logEvent(SchedulerEvent event) {
    // Every running command mounts and yields on every loop. The state snapshot already covers
    // that, so logging those events would only bury the useful ones.
    if (event instanceof SchedulerEvent.Mounted || event instanceof SchedulerEvent.Yielded) {
      return;
    }
    m_eventLog.append(event.toString());
  }
}
