/*
 *     Copyright 2025 Siroshun09
 *
 *     Licensed under the Apache License, Version 2.0 (the "License");
 *     you may not use this file except in compliance with the License.
 *     You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 *     Unless required by applicable law or agreed to in writing, software
 *     distributed under the License is distributed on an "AS IS" BASIS,
 *     WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     See the License for the specific language governing permissions and
 *     limitations under the License.
 */

plugins {
    alias(libs.plugins.mavenCentralPortal)
    // Applied in the modules: loaded here once, so that the modules share the plugin classes (and Spotless' build service)
    alias(libs.plugins.javaLib) apply false
    alias(libs.plugins.jcommon) apply false
}

centralPortal { modules(":configapi-core", ":configapi-codec", ":configapi-serialization-record", ":configapi-bom", ":configapi-format-binary", ":configapi-format-gson", ":configapi-format-jackson", ":configapi-format-properties", ":configapi-format-yaml") }
