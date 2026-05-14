package org.trypticon.gradle.plugins.travelagent;

import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.tasks.testing.Test;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TravelAgentPluginTest {

    @Mock
    private Project project;

    @Mock
    private Task task;

    private TravelAgentPlugin plugin;

    @BeforeEach
    void setup() {
        plugin = new TravelAgentPlugin();
    }

    @Test
    void testApply_ProjectIsNull_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> plugin.apply(null));
    }

    @Test
    void testApply_ProjectIsNotNull_DoesNotThrowException() {
        plugin.apply(project);
        verify(project, times(1)).getExtensions();
    }

    @Test
    void testApply_ProjectIsNotNull_GlobalExtensionIsCreated() {
        plugin.apply(project);
        verify(project, times(1)).getExtensions().create(eq("travelAgent"), any());
    }

    @Test
    void testApply_ProjectIsNotNull_TaskExtensionIsCreated() {
        when(project.getTasks()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(project.getTasks().withType(any())).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        plugin.apply(project);
        verify(project.getTasks().withType(any()), times(1)).configureEach(any());
    }

    @Test
    void testApply_ProjectIsNotNull_PreferredLanguageIsSet() {
        when(project.findProperty("travelagent.language")).thenReturn("en");
        when(project.findProperty("travelagent.country")).thenReturn("US");
        when(project.findProperty("travelagent.timezone")).thenReturn("UTC");
        plugin.apply(project);
        verify(project.getExtensions().create(eq("travelAgent"), any()), times(1)).prefer(eq("en"), eq("US"), eq("UTC"));
    }

    @Test
    void testApply_ProjectIsNotNull_PreferredLanguageIsNull() {
        when(project.findProperty("travelagent.language")).thenReturn(null);
        when(project.findProperty("travelagent.country")).thenReturn(null);
        when(project.findProperty("travelagent.timezone")).thenReturn(null);
        plugin.apply(project);
        verify(project.getExtensions().create(eq("travelAgent"), any()), times(1)).prefer(any(), any(), any());
    }

    @Test
    void testApply_ProjectIsNotNull_TaskExtensionIsAddedToTask() {
        when(project.getTasks()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(project.getTasks().withType(any())).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(task.getExtensions()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        plugin.apply(project);
        verify(task, times(1)).getExtensions().create(eq("travelAgent"), any());
    }

    @Test
    void testApply_ProjectIsNotNull_JvmArgumentProviderIsAddedToTask() {
        when(project.getTasks()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(project.getTasks().withType(any())).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(task.getJvmArgumentProviders()).thenReturn(mock(java.util.List.class));
        plugin.apply(project);
        verify(task, times(1)).getJvmArgumentProviders().add(any());
    }

    @Test
    void testApply_ProjectIsNotNull_TaskIsOfTypeTest() {
        when(project.getTasks()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(project.getTasks().withType(any())).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(task.getExtensions()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        plugin.apply(project);
        verify(project.getTasks().withType(any()), times(1)).configureEach(any());
    }

    @Test
    void testApply_ProjectIsNotNull_TaskIsNotOfTypeTest() {
        when(project.getTasks()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(project.getTasks().withType(any())).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(task.getExtensions()).thenReturn(mock(org.gradle.api.tasks.TaskContainer.class));
        when(task.getClass()).thenReturn(Object.class);
        plugin.apply(project);
        verify(project.getTasks().withType(any()), never()).configureEach(any());
    }
}