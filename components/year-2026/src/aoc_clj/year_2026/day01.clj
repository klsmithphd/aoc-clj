(ns aoc-clj.year-2026.day01
  "Solution to https://adventofcode.com/2026/day/1")

;; Input parsing
(defn parse
  [input]
  (map read-string input))

;; Puzzle logic
(defn id-frequencies
  [ids]
  (->> ids
       frequencies
       (sort-by val >)))

(defn most-frequent-3-ids
  [ids]
  (->> ids
       id-frequencies
       (take 3)
       (map first)))

(defn least-frequent-3-ids
  [ids]
  (->> ids
       id-frequencies
       (take-last 3)
       (map first)))

(defn product
  [coll]
  (reduce * coll))

;; Puzzle solutions
(defn part1
  "What do you get if you multiply together the three IDs which appear most often?"
  [ids]
  (product (most-frequent-3-ids ids)))

(defn part2
  "What do you get if you multiply together the three IDs which appear least often?"
  [ids]
  (product (least-frequent-3-ids ids)))
