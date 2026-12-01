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

(defn most-frequent-3-id-product
  [ids]
  (->> ids
       most-frequent-3-ids
       (reduce *)))

;; Puzzle solutions
(defn part1
  [ids]
  (most-frequent-3-id-product ids))

(defn part2
  [_]
  :not-implemented)
