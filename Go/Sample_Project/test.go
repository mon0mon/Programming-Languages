package main

func main() {
	//name, age, likesGo := "jeff", 75, true
	var year int = 2021
	var p *int = &year

	print(year)
	print(p)
	print(&p)
}
