(ns twelve-days
  (:require [clojure.pprint :refer [cl-format]]
            [clojure.string :as cs]))

(def days ["first"
           "second"
           "third"
           "fourth"
           "fifth"
           "sixth"
           "seventh"
           "eighth"
           "ninth"
           "tenth"
           "eleventh"
           "twelfth"])

(def lines ["a Partridge in a Pear Tree"
            "two Turtle Doves, and "
            "three French Hens, "
            "four Calling Birds, "
            "five Gold Rings, "
            "six Geese-a-Laying, "
            "seven Swans-a-Swimming, "
            "eight Maids-a-Milking, "
            "nine Ladies Dancing, "
            "ten Lords-a-Leaping, "
            "eleven Pipers Piping, "
            "twelve Drummers Drumming, "])


(defn opening-line
  [day]
  (str "On the " (days day) " day of Christmas my true love gave to me: "))

(defn remaining-lines [start-verse]
  (let [lines (->> ()
                   (reduce (fn [l acc] (cons acc l)) lines)
                   (take start-verse)
                   reverse)]
    (apply str lines)))

(defn recite-one-line [verse]
  (str (opening-line (dec verse)) (remaining-lines verse) "."))

(defn recite
  "Returns the lyrics of the song: 'The Twelve Days of Christmas.'"
  [start-verse end-verse]
  (loop [verse start-verse
         song nil]
    (if (> verse end-verse)
      (apply str (butlast song))
      (recur (inc verse) (str song (recite-one-line verse) "\n")))))


