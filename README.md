# MusicApp
First Screen
               Column() {

                    Text("Welcome to music app")

                    Button(onClick = {
                        val intent = Intent(this@MainActivity, AddtoPlaylist::class.java)
                        startActivity(intent)

                    }
                    ) { Text("Add to playlist") }


                    Button(onClick = {}
                    ) {
                        Text("Detailed view")

                    }

                    Button(onClick = {
                        finishAffinity()

                    }
                    ) { Text("Exit") }


                }
            }
        }
    }
}

Second screen
               Column() {
                    Text("Welcome to music app")

                    Button(onClick = {


                    }) { Text("Song Title") }

                    Button(onClick = {

                    }) { Text("Artist Name") }

                    Button(onClick = {

                    }) { Text("Rate 1 - 5") }

                    Button(onClick = {

                    }) { Text("Comments") }

                    Row() {
                        Button(onClick = {

                        }) { Text("Save") }

                        Button(onClick = {
                            val intent = Intent(this@AddtoPlaylist, MainActivity::class.java)
                            startActivity(intent)

                        }) { Text("Home") }
                    }
                }
            }

        }
    }
}

Third Screen
          Column() {
                    Button(onClick = {

                    }) { Text("Display List") }

                    Button(onClick = {

                    }) { Text("Average Rating") }

                    Button(onClick = {
                        val intent = Intent(this@DetailedView, MainActivity::class.java)
                        startActivity(intent)

                    }) { Text("Home") }
                }


            }

        }


    }}
