(ns aoc-clj.year-2026.day03-test
  (:require [clojure.test :refer [deftest testing is]]
            [aoc-clj.util.interface :as u]
            [aoc-clj.year-2026.day03 :as d03]))
(def d03-s01-raw
  ["#...#"
   "....."
   "....."
   "....."
   "#...#"])

;; One squares
(def d03-s01 {0 #{0 4} 1 #{} 2 #{} 3 #{} 4 #{0 4}})
(def d03-s02 {0 #{1 4} 1 #{} 2 #{} 3 #{1 4} 4 #{}})
(def d03-s03 {0 #{} 1 #{} 2 #{1 2} 3 #{1 2} 4 #{}})
(def d03-s04 {0 #{0 2 3 4}
              1 #{1 2 4}
              2 #{0 1 3 4}
              3 #{1 3}
              4 #{1 2 4}})

;; Two squares
(def d03-s05 {0 #{0 3} 1 #{1 2} 2 #{1 2} 3 #{0 3}})
(def d03-s06 {0 #{0 4} 1 #{} 2 #{2 4} 3 #{} 4 #{0 2 4}})
(def d03-s07 {0 #{0 4} 1 #{} 2 #{2 6} 3 #{} 4 #{0 4} 5 #{} 6 #{2 6}})
(def d03-s08 {0 #{1 2} 1 #{1 2 4} 2 #{} 3 #{0 2 3} 4 #{2 3}})

;; Five squares
(def d03-s09 {0 #{0 2 4} 1 #{} 2 #{0 2 4} 3 #{} 4 #{0 2 4}})

;; Thirty squares
(def d03-s10 {0 #{0 1 2 3 4}
              1 #{0 1 2 3 4}
              2 #{0 1 2 3 4}
              3 #{0 1 2 3 4}
              4 #{0 1 2 3 4}})

(deftest parse-test
  (testing "Correctly parses the input"
    (is (= d03-s01 (d03/parse d03-s01-raw)))))

(deftest square-test
  (testing "Computes the numbers of square configurations of trees in the input"
    (is (= 1 (d03/squares d03-s01)))
    (is (= 1 (d03/squares d03-s02)))
    (is (= 1 (d03/squares d03-s03)))
    (is (= 1 (d03/squares d03-s04)))

    (is (= 2 (d03/squares d03-s05)))
    (is (= 2 (d03/squares d03-s06)))
    (is (= 2 (d03/squares d03-s07)))
    (is (= 2 (d03/squares d03-s08)))

    (is (= 5 (d03/squares d03-s09)))

    (is (= 30 (d03/squares d03-s10)))))


(def day03-input (u/parse-puzzle-input d03/parse 2026 3))

(deftest part1-test
  (testing "Reproduces the answer for day03, part1"
    (is (= 380 (d03/part1 day03-input)))))

(deftest part2-test
  (testing "Reproduces the answer for day03, part2"
    (is (= :not-implemented (d03/part2 day03-input)))))
