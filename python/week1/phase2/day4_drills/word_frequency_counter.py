
def word_frequency_counter(sentence):
   word_counter ={}
   words = sentence.split(" ")
   for word in words:
      if word_counter.get(word):
         value = word_counter.get(word)
         word_counter.update({word:value+1 })
      else:
         word_counter.update({word: 1})
   return word_counter

sentence = 'python is a fun language python is smooth like a real python'

result = word_frequency_counter(sentence)

print(result)