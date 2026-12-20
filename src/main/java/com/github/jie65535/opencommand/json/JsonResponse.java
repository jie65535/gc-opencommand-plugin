/*
 * gc-opencommand
 * Copyright (C) 2022  jie65535
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published
 * by the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.github.jie65535.opencommand.json;

public final class JsonResponse {
    public int retcode = 200;
    public String message = "Success";
    public Object data;

    // Optional discovery fields. Older clients still read the plugin version from data.
    public String serverFamily;
    public String gameVersion;

    public static JsonResponse ping(String version) {
        var response = new JsonResponse(version);
        response.gameVersion = emu.grasscutter.GameConstants.VERSION;
        // RoutesConfig alone identifies a Javalin API, not a particular command dialect.
        if (hasCommand("AvatarCommand") && hasCommand("KresnikCommand")) {
            response.serverFamily = "AstaPS";
        } else if (hasCommand("erCommand") && hasCommand("SceneTeleporterCommand")) {
            response.serverFamily = "LunaGC";
        } else if (hasCommand("SetConstCommand") && hasCommand("KillAllCommand")) {
            response.serverFamily = "Grasscutter";
        }
        return response;
    }

    private static boolean hasCommand(String name) {
        var path = "/emu/grasscutter/command/commands/" + name + ".class";
        return emu.grasscutter.Grasscutter.class.getResource(path) != null;
    }

    public JsonResponse() {

    }

    public JsonResponse(int code, String message) {
        this.retcode = code;
        this.message = message;
    }

    public JsonResponse(int code, String message, Object data) {
        this.retcode = code;
        this.message = message;
        this.data = data;
    }

    public JsonResponse(Object data) {
        this.data = data;
    }
}
