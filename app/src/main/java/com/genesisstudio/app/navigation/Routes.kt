package com.genesisstudio.app.navigation

object Routes {
    const val Home = "home"
    const val Projects = "projects"
    const val Settings = "settings"
    const val CreateProject = "create_project"
    const val Workspace = "workspace/{projectId}"

    const val WorkspaceProjectIdArg = "projectId"

    fun workspace(projectId: String): String = "workspace/$projectId"
}
