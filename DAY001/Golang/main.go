package main

import (
	"bufio"
	"fmt"
	"log"
	"os"
	"strconv"
)

// check which are the most common IDs
// extract the most common IDS and multiply them

func checkErr(e error) {
	if e != nil {
		log.Fatal(e)
	}
}

func main() {
	path := "input.txt"

	data, err := os.Open(path)
	checkErr(err)

	freqMap := make(map[int]int)
	sc := bufio.NewScanner(data)
	for sc.Scan() {
		str, err := strconv.Atoi(sc.Text())
		if err != nil {
			log.Fatalf("error: %s", err)
		}
		freqMap[str]++
	}
	if err := sc.Err(); err != nil {
		log.Fatal(err)
	}
	defer data.Close()

	arrRemov := []int{}
	for i := 0; i < 3; i++ {
		maxID := frequency_counter(freqMap)
		arrRemov = append(arrRemov, maxID)
		delete(freqMap, maxID)
	}
	mult := 1
	for _, v := range arrRemov {
		mult = mult * v
	}

	fmt.Println(mult)

	file, err := os.Create("output.txt")
	checkErr(err)
	defer file.Close()

	file.WriteString(strconv.Itoa(mult))
	checkErr(err)
}

func frequency_counter(freqMap map[int]int) int {
	maxID := 0
	maxFreq := 0

	for id, freq := range freqMap {
		if freq > maxFreq {
			maxFreq = freq
			maxID = id
		}
	}

	return maxID
}
