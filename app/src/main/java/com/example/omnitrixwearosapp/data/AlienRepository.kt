package com.example.omnitrixwearosapp.data

import com.example.omnitrixwearosapp.model.Alien

object AlienRepository {
    val allAliens = listOf(
        Alien("heatblast", "Heatblast"),
        Alien("fourarms", "Four Arms"),
        Alien("xlr8", "XLR8"),
        Alien("diamondhead", "Diamondhead"),
        Alien("ghostfreak", "Ghostfreak"),
        Alien("upgrade", "Upgrade"),
        Alien("wildmutt", "Wildmutt"),
        Alien("stinkfly", "Stinkfly"),
        Alien("ripjaws", "Ripjaws"),
        Alien("cannonbolt", "Cannonbolt"),
        Alien("wildvine", "Wildvine"),
        Alien("blitzwolfer", "Blitzwolfer"),
        Alien("snareoh", "Snare-Oh"),
        Alien("frankenstrike", "Frankenstrike"),
        Alien("ditto", "Ditto"),
        Alien("eyeguy", "Eye Guy"),
        Alien("waybig", "Way Big"),
        Alien("arctiguana", "Arctiguana"),
        Alien("upchuck", "Upchuck"),
        Alien("buzzshock", "Buzzshock"),
        Alien("swampfire", "Swampfire"),
        Alien("echoecho", "Echo Echo"),
        Alien("humungousaur", "Humungousaur"),
        Alien("bigchill", "Big Chill"),
        Alien("chromastone", "Chromastone"),
        Alien("brainstorm", "Brainstorm"),
        Alien("goop", "Goop"),
        Alien("alienx", "Alien X"),
        Alien("rath", "Rath"),
        Alien("lodestar", "Lodestar"),
        Alien("waterhazard", "Water Hazard"),
        Alien("ampfibian", "AmpFibian"),
        Alien("armadrillo", "Armadrillo"),
        Alien("nrg", "NRG"),
        Alien("terraspin", "Terraspin"),
        Alien("clockwork", "Clockwork"),
        Alien("feedback", "Feedback"),
        Alien("bloxx", "Bloxx"),
        Alien("gravattack", "Gravattack"),
        Alien("astrodactyl", "Astrodactyl"),
        Alien("atomix", "Atomix")
    )

    private var playlist = allAliens.take(10).toMutableList()

    fun getPlaylist(): List<Alien> = playlist

    fun addToPlaylist(alien: Alien) {
        if (!playlist.contains(alien)) {
            playlist.add(alien)
        }
    }

    fun removeFromPlaylist(alien: Alien) {
        playlist.remove(alien)
    }

    fun updatePlaylist(newPlaylist: List<Alien>) {
        playlist = newPlaylist.toMutableList()
    }
}
