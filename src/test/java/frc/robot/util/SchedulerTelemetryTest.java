// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.wpilib.command3.Command;
import org.wpilib.command3.Coroutine;
import org.wpilib.command3.Scheduler;
import org.wpilib.datalog.DataLogReader;
import org.wpilib.datalog.DataLogRecord;
import org.wpilib.datalog.DataLogWriter;
import org.wpilib.hardware.hal.HAL;

class SchedulerTelemetryTest {
  private static final int kLoops = 3;

  @BeforeEach
  void setUp() {
    assertTrue(HAL.initialize());
  }

  @Test
  void logsLifecycleEventsOnceAndStateEveryLoop() {
    ByteArrayOutputStream output = new ByteArrayOutputStream();
    try (DataLogWriter log = new DataLogWriter(output)) {
      Scheduler scheduler = Scheduler.createIndependentScheduler();
      SchedulerTelemetry telemetry = new SchedulerTelemetry(scheduler, log);
      Command command = Command.noRequirements(Coroutine::park).named("Parked");

      scheduler.schedule(command);
      for (int i = 0; i < kLoops; i++) {
        scheduler.run();
        telemetry.update();
      }
      scheduler.cancel(command);
      log.flush();
    }

    Map<String, List<DataLogRecord>> records = readRecords(output.toByteArray());
    List<String> events =
        records.get(SchedulerTelemetry.kEventsEntry).stream()
            .map(DataLogRecord::getString)
            .toList();

    // Mounted and Yielded events are filtered out, so only the start and the end remain.
    assertEquals(2, events.size(), events::toString);
    assertTrue(events.get(0).startsWith("Scheduled") && events.get(0).contains("Parked"));
    assertTrue(events.get(1).startsWith("Canceled") && events.get(1).contains("Parked"));
    assertEquals(kLoops, records.get(SchedulerTelemetry.kStateEntry).size());
  }

  private static Map<String, List<DataLogRecord>> readRecords(byte[] data) {
    Map<Integer, String> names = new HashMap<>();
    Map<String, List<DataLogRecord>> records = new HashMap<>();
    for (DataLogRecord record : new DataLogReader(ByteBuffer.wrap(data))) {
      if (record.isStart()) {
        names.put(record.getStartData().entry, record.getStartData().name);
      } else if (!record.isControl()) {
        records.computeIfAbsent(names.get(record.getEntry()), k -> new ArrayList<>()).add(record);
      }
    }
    return records;
  }
}
