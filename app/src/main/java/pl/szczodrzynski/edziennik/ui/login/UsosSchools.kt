/*
 * Copyright (c) Kuba Szczodrzyński 2025-1-1.
 */

package pl.szczodrzynski.edziennik.ui.login

import com.google.gson.JsonObject
import pl.szczodrzynski.edziennik.ext.JsonObject

/**
 * Local list of USOS universities/schools.
 *
 * To add a new university:
 * 1. Contact the university's USOS administrator to obtain OAuth credentials
 * 2. Request OAuth 1.0a consumer key and secret for your application
 * 3. Provide callback URL: szkolny://redirect/usos
 * 4. Request scopes: offline_access, studies, grades, events
 * 5. Add the university details below
 *
 * Each university requires:
 * - schoolId: Unique identifier (usually institution code)
 * - instanceUrl: Base URL of USOS installation (must end with /)
 * - oauthConsumerKey: OAuth consumer key from university
 * - oauthConsumerSecret: OAuth consumer secret from university
 */
object UsosSchools {

    val list: List<LoginInfo.Platform> = listOf(
        // AGH University of Science and Technology
        LoginInfo.Platform(
            id = 1,
            name = "AGH Kraków",
            description = "Akademia Górniczo-Hutnicza im. Stanisława Staszica w Krakowie",
            icon = "https://www.agh.edu.pl/fileadmin/default/templates/images/uczelnia/identyfikacja-wizualna/logo-agh.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "agh",
                "instanceUrl" to "https://usosweb.agh.edu.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // University of Warsaw
        LoginInfo.Platform(
            id = 2,
            name = "UW Warszawa",
            description = "Uniwersytet Warszawski",
            icon = "https://www.uw.edu.pl/wp-content/uploads/2020/12/logo-uw-pl.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "uw",
                "instanceUrl" to "https://usosweb.uw.edu.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Jagiellonian University
        LoginInfo.Platform(
            id = 3,
            name = "UJ Kraków",
            description = "Uniwersytet Jagielloński w Krakowie",
            icon = "https://www.uj.edu.pl/documents/10172/84597289/logo-uj-pl.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "uj",
                "instanceUrl" to "https://usosweb.uj.edu.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Warsaw University of Technology
        LoginInfo.Platform(
            id = 4,
            name = "PW Warszawa",
            description = "Politechnika Warszawska",
            icon = "https://www.pw.edu.pl/var/pw/storage/images/uczelnia/wlasciwosci-logo-pw/logo-politechniki-warszawskiej/3844015-1-pol-PL/Logo-Politechniki-Warszawskiej.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "pw",
                "instanceUrl" to "https://usosweb.usos.pw.edu.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Poznań University of Technology
        LoginInfo.Platform(
            id = 5,
            name = "PP Poznań",
            description = "Politechnika Poznańska",
            icon = "https://www.put.poznan.pl/sites/default/files/inline-images/logo-pp-pl-rgb-300.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "put",
                "instanceUrl" to "https://usosweb.put.poznan.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Adam Mickiewicz University
        LoginInfo.Platform(
            id = 6,
            name = "UAM Poznań",
            description = "Uniwersytet im. Adama Mickiewicza w Poznaniu",
            icon = "https://amu.edu.pl/__data/assets/image/0031/236498/logo-uam.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "amu",
                "instanceUrl" to "https://usosweb.amu.edu.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Wrocław University of Science and Technology
        LoginInfo.Platform(
            id = 7,
            name = "PWr Wrocław",
            description = "Politechnika Wrocławska",
            icon = "https://pwr.edu.pl/media/image/logo-pwr.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "pwr",
                "instanceUrl" to "https://usosweb.pwr.edu.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // University of Wrocław
        LoginInfo.Platform(
            id = 8,
            name = "UWr Wrocław",
            description = "Uniwersytet Wrocławski",
            icon = "https://uni.wroc.pl/wp-content/uploads/2019/09/logo-uwr.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "uwr",
                "instanceUrl" to "https://usosweb.uni.wroc.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Gdańsk University of Technology
        LoginInfo.Platform(
            id = 9,
            name = "PG Gdańsk",
            description = "Politechnika Gdańska",
            icon = "https://pg.edu.pl/documents/10659/71824701/logo-pg.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "pg",
                "instanceUrl" to "https://usosweb.eti.pg.gda.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // University of Gdańsk
        LoginInfo.Platform(
            id = 10,
            name = "UG Gdańsk",
            description = "Uniwersytet Gdański",
            icon = "https://ug.edu.pl/sites/default/files/2020-11/logo-ug-pl.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "ug",
                "instanceUrl" to "https://usosweb.ug.edu.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Silesian University of Technology
        LoginInfo.Platform(
            id = 11,
            name = "Polsl Gliwice",
            description = "Politechnika Śląska",
            icon = "https://www.polsl.pl/Style%20Library/Polsl/img/logo-pl.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "polsl",
                "instanceUrl" to "https://usosweb.polsl.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // Łódź University of Technology
        LoginInfo.Platform(
            id = 12,
            name = "PŁ Łódź",
            description = "Politechnika Łódzka",
            icon = "https://p.lodz.pl/sites/default/files/inline-images/logo-pl.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "p.lodz",
                "instanceUrl" to "https://usosweb.p.lodz.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        ),

        // University of Łódź
        LoginInfo.Platform(
            id = 13,
            name = "UŁ Łódź",
            description = "Uniwersytet Łódzki",
            icon = "https://www.uni.lodz.pl/o-uczelni/identyfikacja-wizualna/logo-ul.png",
            screenshot = null,
            formFields = listOf(),
            data = JsonObject(
                "schoolId" to "uni.lodz",
                "instanceUrl" to "https://usosweb.uni.lodz.pl/",
                "oauthConsumerKey" to "YOUR_CONSUMER_KEY_HERE",
                "oauthConsumerSecret" to "YOUR_CONSUMER_SECRET_HERE"
            ),
            storeKey = null
        )
    )
}
