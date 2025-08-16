package main

import (
	"example.com/createmodule"
	"fmt"
)

func main() {
	// Get a greeting message and print it.
	message := createmodule.Hello("Gladys")
	fmt.Println(message)
}
